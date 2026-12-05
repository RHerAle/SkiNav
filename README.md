# SkiNav

SkiNav provides routing and pathfinding for ski resort navigation. The engine runs topological graph traversal, A* shortest path search, difficulty filtering, lift schedules, and ski bus transit connectors across mountain resorts. You get pure Kotlin code with zero platform or UI dependencies.

| File | Role |
|---|---|
| `src/ResortModels.kt` | Data structures for resorts, nodes, edges, seasons, bus schedules, status flags, and route alternatives |
| `src/ResortPathfinder.kt` | A* search over topological ski graphs using a priority queue, Haversine heuristics, and penalty routing |

The `data/` directory contains 83 topological routing graphs: 82 real ski resorts (48 in Italy, 31 in Spain, 2 in France, 1 in China) and `alpine.json`, a synthetic demo network, built from OpenStreetMap and the Copernicus GLO-30 digital elevation model.

## Architecture and Cost Model

### 1. Graph Formulation
SkiNav models each ski resort as a directed multigraph $G = (V, E)$:
- **Vertices ($V$):** Mountain summits, valley bases, lift terminals, and piste intersections, with terrain elevation (`ele`) when available.
- **Edges ($E$):** Piste runs (difficulties `green`, `blue`, `red`, `black`, or omitted when unlabelled in OpenStreetMap), lifts (`chairlift`, `gondola`, `cable_car`, `drag_lift`, `mixed_lift`, `funicular`), walking connectors (`walk`), and shuttle routes (`bus`).
- **Direction:** Walking connectors, ski buses, and enclosed aerial lifts allow bidirectional travel unless marked with `bidirectional = false`. Downhill ski slopes permit one-way descent. Elevation gain and loss follow the signed height difference and direction of travel.

### 2. A* Pathfinding and Cost Function
To route from start node $s$ to destination $d$, the engine minimizes:

$$f(n) = g(n) + h(n)$$

where:
- **$g(n)$** is the accumulated cost from $s$ to $n$.
- **$h(n)$** is the Haversine heuristic estimating remaining travel minutes:
  $$h(n) = \frac{\text{haversine}(n, d)}{v_{\text{ref}}} \times 60$$
  with reference speed $v_{\text{ref}} = 20\text{ km/h}$.
- **Edge Cost ($c(e)$):**
  - **Fastest Route:** Uses travel time:
    $$c(e) = \text{duration}(e)$$
  - **Easiest / Scenic Route:** Adds penalties to steep runs and road transfers:
    - `green` slope: $+0\text{ min}$
    - `blue` slope: $+2\text{ min}$
    - `red` slope: $+7\text{ min}$
    - `black` or unlabelled slope: $+18\text{ min}$
    - `bus`: $+6\text{ min}$
    - `walk`: $+2\text{ min}$
- **Difficulty Filtering (`maxDifficulty`):** Slopes above your selected threshold drop out before search expansion. Slopes with no difficulty in OpenStreetMap count as the hardest and pass only when no upper limit is set.
- **Alternative Routes (`findRouteAlternatives`):** You can query fastest, easiest, and bus-free routes in one pass.

## Topological Graphs (`data/*.json`)

The `data/` directory holds 83 routing graphs (82 real ski resorts and 1 synthetic demo network) catalogued in `data/index.json`. See [`data/README.md`](data/README.md) for the generated table with slope kilometres, lift counts, elevations, and OpenStreetMap extract dates for every resort.

## Data License and Attribution

© OpenStreetMap contributors (`https://www.openstreetmap.org/copyright`). The topological network data in `data/*.json` forms a Derivative Database of OpenStreetMap data under the Open Database License (ODbL) 1.0 ([`LICENSE-DATA`](LICENSE-DATA)).

Node elevations and edge height differences come from the Copernicus GLO-30 digital elevation model, produced using Copernicus WorldDEM-30 © DLR e.V. 2010-2014 and © Airbus Defence and Space GmbH 2014-2018 provided under COPERNICUS by the European Union and ESA; all rights reserved.

## Code License

© 2026 SkiNav contributors. Source code is licensed under the GNU Affero General Public License, version 3 ([`LICENSE`](LICENSE)).

Commercial licenses remain available from the author upon request.

## Contributing

Read [`CONTRIBUTING.md`](CONTRIBUTING.md) and [`FLA.md`](FLA.md).
