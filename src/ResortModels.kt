// SkiNav
// © 2026 RHerAle
// SPDX-License-Identifier: AGPL-3.0-only
package com.skitracker.nav

// ponytail: compact data models
/**
 * Una estación en el índice (`scripts/indice_estaciones.py`). Además de sus cifras, lleva lo que la lista de estaciones
 * necesita sin abrir el grafo: dónde está y el resumen de sus remontes y pistas. Lo nuevo es opcional: Gson deja a null
 * lo que no trae el JSON aunque el tipo no lo admita.
 */
data class ResortSummary(
    val id: String,
    val name: String,
    val country: String,
    val flag: String = "🏔️",
    val stats: ResortStats? = null,
    val center: List<Double>? = null,
    /** Esquina suroeste y esquina noreste, en latitud y longitud. */
    val bounds: List<List<Double>>? = null,
    val liftGroups: List<LiftGroup>? = null,
    /** Pistas distintas por nombre, contadas como la hoja de estado. */
    val slopeCount: Int? = null,
    /** Código ISO 3166 del país: ES, IT, FR, CN. */
    val countryCode: String? = null,
    /** Zona horaria IANA de la estación: Europe/Madrid, Asia/Shanghai. Los horarios de los remontes son de esa hora. */
    val timezone: String? = null,
    val season: Season? = null
)

/**
 * La temporada de una estación, en días del año (MM-DD), con su fuente. Dentro de ella, la falta de nieve natural no
 * cierra la estación en la previsión, porque muchas abren con nieve producida.
 */
data class Season(val start: String? = null, val end: String? = null, val source: String? = null)

/** Los remontes de una estación con el mismo horario, y cuántos de ellos para el viento. */
data class LiftGroup(val hours: String? = null, val exposed: Int = 0, val total: Int = 0)
data class ResortStats(val slopes: String = "", val lifts: Int = 0, val elevation: String = "", val drop: String = "")
/** Un nodo del grafo; `ele` es su cota en metros, del modelo del terreno, si se conoce. */
data class ResortNode(val id: String, val name: String, val lat: Double, val lng: Double, val type: String = "station", val ele: Int? = null)
data class BusSchedule(val lineName: String? = null, val startTime: String = "08:30", val endTime: String = "17:30", val frequencyMinutes: Int = 15, val exactDepartures: List<String>? = null)
enum class EdgeStatus { OPEN, CLOSED, ON_HOLD }

data class ResortEdge(
    val id: String,
    val name: String,
    val type: String,
    val from: String,
    val to: String,
    val distance: Double = 0.0,
    val duration: Double = 2.0,
    val elevation: Double? = null,
    val difficulty: String? = null,
    val subtype: String? = null,
    val bidirectional: Boolean? = null,
    val geometry: List<List<Double>>? = null,
    val schedule: BusSchedule? = null,
    val operatingHours: String? = null
)

data class SkiResort(
    val id: String,
    val name: String,
    val country: String,
    val flag: String? = "🏔️",
    val bounds: List<List<Double>>,
    val center: List<Double>,
    val stats: ResortStats,
    val nodes: List<ResortNode>,
    val edges: List<ResortEdge>,
    val countryCode: String? = null,
    val timezone: String? = null,
    val season: Season? = null
) {
    @Transient @Volatile private var nodeMapCache: Map<String, ResortNode>? = null
    @Transient @Volatile private var outgoingCache: Map<String, List<RouteNeighbor>>? = null
    @Transient @Volatile private var selectableLocationsCache: List<ResortNode>? = null
    @Transient @Volatile private var maxSpeedCache: Double? = null

    // ponytail: lazy cache map lookup
    fun getNode(nodeId: String): ResortNode? =
        (nodeMapCache ?: nodes.associateBy { it.id }.also { nodeMapCache = it })[nodeId]

    // ponytail: cached adjacency list per resort eliminates full-graph rebuilds in A*
    fun getOutgoingNeighbors(nodeId: String): List<RouteNeighbor> =
        (outgoingCache ?: buildAdjacency().also { outgoingCache = it })[nodeId] ?: emptyList()

    private fun buildAdjacency(): Map<String, List<RouteNeighbor>> {
        val map = HashMap<String, MutableList<RouteNeighbor>>(nodes.size)
        for (node in nodes) map[node.id] = ArrayList()
        for (edge in edges) {
            map[edge.from]?.add(RouteNeighbor(edge.to, edge, false))
            val rev = edge.bidirectional != false && (
                edge.bidirectional == true || edge.type == "bus" || edge.type == "walk" ||
                (edge.type == "lift" && edge.subtype in BIDIRECTIONAL_LIFTS)
            )
            if (rev) map[edge.to]?.add(RouteNeighbor(edge.from, edge, true))
        }
        return map
    }

    fun getSelectableLocations(): List<ResortNode> =
        selectableLocationsCache ?: (
            nodes.filter { it.type == "station" }.sortedBy { it.name } +
                nodes.filter { it.type == "intersection" && it.name.isNotBlank() && !it.name.startsWith("Junction #") }.sortedBy { it.name }
        ).also { selectableLocationsCache = it }

    fun maxImpliedSpeedKmh(): Double = maxSpeedCache ?: run {
        var maxFound = 0.0
        for (e in edges) {
            val from = getNode(e.from) ?: continue
            val to = getNode(e.to) ?: continue
            val dur = if (e.duration > 0) e.duration else 2.0
            val speed = ResortPathfinder.haversineKm(from.lat, from.lng, to.lat, to.lng) / (dur / 60.0)
            if (speed > maxFound) maxFound = speed
        }
        maxOf(60.0, maxFound).also { maxSpeedCache = it }
    }
}

val BIDIRECTIONAL_LIFTS = setOf("gondola", "cable_car", "mixed_lift", "funicular")
class RouteNeighbor(val nodeId: String, val edge: ResortEdge, val reverse: Boolean)

data class RouteFilters(
    val maxDifficulty: String = "black",
    val includeBus: Boolean = true,
    val fastestRoute: Boolean = true,
    val closedEdgeIds: Set<String> = emptySet(),
    val departureTimeMinutes: Int? = null
)

data class RouteStep(
    val from: String,
    val to: String,
    val edge: ResortEdge,
    val reverse: Boolean = false,
    val waitMinutes: Int = 0,
    val nextDepartureTime: String? = null
)

data class RouteStats(
    val distanceKm: String,
    val timeMinutes: Int,
    val elevationGainMeters: Int,
    val elevationLossMeters: Int,
    val slopesCount: Int,
    val liftsCount: Int,
    val busesCount: Int,
    val walksCount: Int,
    val difficulties: List<String>,
    val totalWaitMinutes: Int = 0
)

data class RouteAlternative(val name: String, val path: List<RouteStep>, val stats: RouteStats, val type: String)
