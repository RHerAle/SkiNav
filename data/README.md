# SkiNav resort graphs

83 routing graphs, one per file: 82 real ski resorts (48 in Italy, 31 in Spain, 2 in France, 1 in China) and `alpine.json`, a synthetic demo network. SkiApp builds the real ones from OpenStreetMap and the Copernicus GLO-30 elevation model; SkiNav publishes the same files.

## Licence and attribution

These files form a Derivative Database of OpenStreetMap data, © OpenStreetMap contributors (https://www.openstreetmap.org/copyright), published under the Open Database License (ODbL) 1.0. Read the full text in `LICENSE-DATA` and at https://opendatacommons.org/licenses/odbl/1-0/.

Node elevations and edge height differences come from the Copernicus GLO-30 digital elevation model, produced using Copernicus WorldDEM-30 © DLR e.V. 2010-2014 and © Airbus Defence and Space GmbH 2014-2018 provided under COPERNICUS by the European Union and ESA; all rights reserved.

Each release tag of SkiApp offers the copy of the Derivative Database under section 4.6 of the ODbL.

## What each graph holds

- Slopes and lifts are OpenStreetMap ways. No ski buses, and no slopes, lifts or links invented to join sectors. Walking links join way ends that lie within 140 m of each other between lift stations, or 70 m elsewhere, plus the OpenStreetMap `connection` pistes.
- Lifts that OpenStreetMap marks as disused, abandoned, proposed, private or not yet open are left out, and so are off-piste runs (`freeride`, `extreme`) and slopes drawn only as areas.
- A slope with no difficulty in OpenStreetMap has no `difficulty` field, and the router treats it as the hardest.
- `sources.osm` is the date of the OpenStreetMap data behind the graph (2026-11-23 to 2026-12-03 in this set) and `sources.generated` the day the graph was built.
- `timezone` is the resort's IANA time zone. Lift `operatingHours` use that local time and are generic: 08:30-17:00 for gondolas, cable cars and funiculars, 08:45-16:45 for every other lift. They feed a forecast, not a timetable.
- `season` is the window (MM-DD) in which little natural snow does not close the resort in the SkiApp forecast. 81 resorts use the generic 12-01 to 04-15; `beidahu` carries its own dates. `season.source` (in Spanish) says where each window comes from.

## Resorts

| ID | Name | Country | Slopes | Lifts | Elevation | OSM data |
|---|---|---|---|---|---|---|
| `beidahu` | Beidahu | China | 59.6 km | 16 | 506m - 1398m | 2026-12-03 |
| `alpe` | Alpe d'Huez | France | 158.5 km | 73 | 725m - 3295m | 2026-12-03 |
| `les3vallees` | Les 3 Vallées | France | 479.4 km | 161 | 617m - 3217m | 2026-12-03 |
| `trecime` | 3 Zinnen Dolomites (Sexten) | Italy | 74.9 km | 27 | 1135m - 2221m | 2026-12-03 |
| `abetone` | Abetone - Val di Luce | Italy | 36.8 km | 17 | 1244m - 1888m | 2026-12-03 |
| `folgaria` | Alpe Cimbra (Folgaria - Lavarone) | Italy | 43.7 km | 31 | 1176m - 1818m | 2026-12-03 |
| `alpelusia` | Alpe Lusia - San Pellegrino | Italy | 50.2 km | 16 | 1216m - 2515m | 2026-12-03 |
| `altabadia` | Alta Badia | Italy | 108.5 km | 59 | 1341m - 2521m | 2026-12-03 |
| `roccaraso` | Alto Sangro - Roccaraso | Italy | 63.3 km | 28 | 1292m - 2137m | 2026-12-03 |
| `aprica` | Aprica | Italy | 34.1 km | 14 | 1157m - 2254m | 2026-12-03 |
| `arabba` | Arabba - Marmolada | Italy | 50.6 km | 19 | 1452m - 3205m | 2026-12-03 |
| `bardonecchia` | Bardonecchia | Italy | 51.9 km | 20 | 1275m - 2707m | 2026-12-03 |
| `belpiano` | Belpiano - Passo Resia (Schöneben) | Italy | 25.4 km | 14 | 1461m - 2381m | 2026-12-03 |
| `bormio` | Bormio | Italy | 27.9 km | 14 | 1202m - 3011m | 2026-12-03 |
| `cervinia` | Breuil-Cervinia Valtournenche | Italy | 118.5 km | 39 | 1560m - 3891m | 2026-12-03 |
| `madonna` | Campiglio Dolomiti di Brenta | Italy | 100.5 km | 41 | 793m - 2510m | 2026-12-03 |
| `carezza` | Carezza Dolomites | Italy | 23.6 km | 13 | 1128m - 2316m | 2026-12-03 |
| `chiesa` | Chiesa in Valmalenco (Alpe Palù) | Italy | 10.4 km | 9 | 986m - 2350m | 2026-12-03 |
| `cortina` | Cortina d'Ampezzo | Italy | 81.6 km | 29 | 1208m - 3110m | 2026-12-03 |
| `courmayeur` | Courmayeur Mont Blanc | Italy | 37.2 km | 22 | 1207m - 2741m | 2026-12-03 |
| `folgarida` | Folgarida - Marilleva | Italy | 44.3 km | 27 | 814m - 2167m | 2026-12-03 |
| `foppolo` | Foppolo - Carona (Brembo Ski) | Italy | 15.3 km | 10 | 1129m - 2152m | 2026-12-03 |
| `gitschberg` | Gitschberg Jochtal | Italy | 30.3 km | 14 | 1305m - 2494m | 2026-12-03 |
| `kronplatz` | Kronplatz - Plan de Corones | Italy | 75.7 km | 26 | 923m - 2272m | 2026-12-03 |
| `lathuile` | La Thuile (Espace San Bernardo) | Italy | 77.3 km | 19 | 1469m - 2609m | 2026-12-03 |
| `limone` | Limone Piemonte (Riserva Bianca) | Italy | 39.9 km | 17 | 1053m - 2053m | 2026-12-03 |
| `livigno` | Livigno | Italy | 74.1 km | 31 | 1812m - 2790m | 2026-12-03 |
| `madesimo` | Madesimo Valchiavenna | Italy | 25.5 km | 10 | 1539m - 2235m | 2026-12-03 |
| `mondole` | Mondolè Ski (Prato Nevoso - Artesina) | Italy | 71.4 km | 26 | 787m - 2089m | 2026-12-03 |
| `cimone` | Monte Cimone | Italy | 30.1 km | 15 | 1303m - 1971m | 2026-12-03 |
| `zoncolan` | Monte Zoncolan | Italy | 22.5 km | 16 | 890m - 1964m | 2026-12-03 |
| `monterosa` | Monterosa Ski | Italy | 65.3 km | 26 | 1203m - 3254m | 2026-12-03 |
| `ovindoli` | Ovindoli & Campo Felice | Italy | 14.9 km | 12 | 1425m - 2060m | 2026-12-03 |
| `paganella` | Paganella Ski (Andalo) | Italy | 32.9 km | 16 | 1026m - 2124m | 2026-12-03 |
| `pianidibobbio` | Piani di Bobbio - Valtorta | Italy | 16.3 km | 12 | 811m - 1859m | 2026-12-03 |
| `pila` | Pila | Italy | 50.6 km | 16 | 571m - 2720m | 2026-12-03 |
| `plose` | Plose (Bressanone) | Italy | 22.1 km | 8 | 1037m - 2502m | 2026-12-03 |
| `pontedilegno` | Pontedilegno-Tonale | Italy | 53.7 km | 28 | 1121m - 2993m | 2026-12-03 |
| `racines` | Racines-Giovo (Ratschings-Jaufen) | Italy | 23.6 km | 12 | 1294m - 2140m | 2026-12-03 |
| `sandomenico` | San Domenico di Varzo | Italy | 18.5 km | 6 | 1370m - 2487m | 2026-12-03 |
| `sanmartino` | San Martino di Castrozza - Passo Rolle | Italy | 41.4 km | 19 | 1409m - 2614m | 2026-12-03 |
| `santacaterina` | Santa Caterina Valfurva | Italy | 21.9 km | 8 | 1723m - 2878m | 2026-12-03 |
| `obereggen` | Ski Center Latemar (Obereggen-Pampeago) | Italy | 37.5 km | 20 | 1056m - 2421m | 2026-12-03 |
| `civetta` | Ski Civetta (Alleghe - Val di Zoldo) | Italy | 50.8 km | 27 | 979m - 2079m | 2026-12-03 |
| `solda` | Solda all'Ortles (Sulden) | Italy | 34.1 km | 11 | 1807m - 3212m | 2026-12-03 |
| `speikboden` | Speikboden & Klausberg (Valle Aurina) | Italy | 23.9 km | 9 | 1036m - 2477m | 2026-12-03 |
| `tarvisio` | Tarvisio - Monte Lussari | Italy | 21.7 km | 16 | 748m - 1773m | 2026-12-03 |
| `valgardena` | Val Gardena - Alpe di Siusi | Italy | 169.7 km | 86 | 1010m - 2508m | 2026-12-03 |
| `valsenales` | Val Senales (Schnalstal) | Italy | 31.0 km | 11 | 2004m - 3198m | 2026-12-03 |
| `valdifassa` | Val di Fassa (Belvedere - Col Rodella) | Italy | 53.0 km | 27 | 1344m - 2436m | 2026-12-03 |
| `vialattea` | Via Lattea (Sestriere - Sauze d'Oulx) | Italy | 238.3 km | 82 | 1361m - 2786m | 2026-12-03 |
| `altocampoo` | Alto Campoo | Spain | 18.5 km | 11 | 1642m - 2118m | 2026-12-03 |
| `javalambre` | Aramón Javalambre | Spain | 8.0 km | 9 | 1674m - 2002m | 2026-11-23 |
| `valdelinares` | Aramón Valdelinares | Spain | 8.1 km | 11 | 1736m - 1980m | 2026-11-23 |
| `astun` | Astún | Spain | 32.1 km | 17 | 1660m - 2271m | 2026-11-23 |
| `baqueira` | Baqueira Beret | Spain | 136.1 km | 34 | 1479m - 2597m | 2026-11-23 |
| `boitaull` | Boí Taüll | Spain | 33.2 km | 9 | 2039m - 2744m | 2026-11-23 |
| `manzaneda` | Cabeza de Manzaneda | Spain | 12.0 km | 6 | 1505m - 1761m | 2026-12-03 |
| `candanchu` | Candanchú | Spain | 25.3 km | 24 | 1517m - 2237m | 2026-11-23 |
| `cerler` | Cerler | Spain | 58.6 km | 21 | 1128m - 2619m | 2026-11-23 |
| `espot` | Espot Esquí | Spain | 19.2 km | 6 | 1512m - 2286m | 2026-11-23 |
| `formigal` | Formigal-Panticosa | Spain | 95.7 km | 24 | 1500m - 2259m | 2026-11-23 |
| `fuentesdeinvierno` | Fuentes de Invierno | Spain | 8.5 km | 5 | 1493m - 1948m | 2026-12-03 |
| `lamolina` | La Molina | Spain | 89.4 km | 31 | 1615m - 2519m | 2026-11-23 |
| `lapinilla` | La Pinilla | Spain | 10.8 km | 12 | 1484m - 2037m | 2026-12-03 |
| `lunada` | Lunada | Spain | 2.1 km | 5 | 1238m - 1461m | 2026-12-03 |
| `masella` | Masella | Spain | 62.2 km | 23 | 1615m - 2519m | 2026-11-23 |
| `panticosa` | Panticosa | Spain | 18.1 km | 15 | 1147m - 2200m | 2026-11-23 |
| `portaine` | Port Ainé | Spain | 20.2 km | 8 | 1682m - 2425m | 2026-11-23 |
| `portdelcomte` | Port del Comte | Spain | 25.2 km | 13 | 1744m - 2123m | 2026-11-23 |
| `navacerrada` | Puerto de Navacerrada | Spain | 0.7 km | 6 | 1710m - 2172m | 2026-12-03 |
| `santaines` | Punto de Nieve Santa Inés | Spain | 0.9 km | 2 | 1754m - 1835m | 2026-12-03 |
| `sanisidro` | San Isidro | Spain | 23.1 km | 14 | 1500m - 2019m | 2026-12-03 |
| `sierranevada` | Sierra Nevada | Spain | 104.1 km | 21 | 2140m - 3300m | 2026-12-03 |
| `lacovatilla` | Sierra de Béjar - La Covatilla | Spain | 13.8 km | 4 | 1969m - 2351m | 2026-12-03 |
| `tavascan` | Tavascan | Spain | 3.6 km | 3 | 1711m - 2198m | 2026-11-23 |
| `valdesqui` | Valdesquí | Spain | 18.9 km | 15 | 1871m - 2261m | 2026-12-03 |
| `valdezcaray` | Valdezcaray | Spain | 14.9 km | 9 | 1546m - 2132m | 2026-12-03 |
| `valgrande` | Valgrande-Pajares | Spain | 14.7 km | 5 | 1452m - 1843m | 2026-12-03 |
| `valldenuria` | Vall de Núria | Spain | 5.6 km | 7 | 1964m - 2253m | 2026-11-23 |
| `leitariegos` | Valle Laciana - Leitariegos | Spain | 6.0 km | 6 | 1513m - 1790m | 2026-12-03 |
| `vallter2000` | Vallter 2000 | Spain | 12.7 km | 9 | 2009m - 2494m | 2026-11-23 |
| `alpine` | Alpine Valley Resort | Demo | 60 km | 15 | 1550m - 2400m | synthetic |
