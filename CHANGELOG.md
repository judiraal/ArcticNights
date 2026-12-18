# Arctic Nights changes

## 1.3.3 — changes since 1.2.3

Prepared on 18 December 2026 for Minecraft 1.21.1 on NeoForge.

### Existing worlds

- Keep the original world-generation configuration. The non-legacy temperature bands now also apply to Overworld temperature queries outside initial biome generation. This may affect other mods that sample climate.
- Setting `daysPerSeason` to zero now removes the seasonal daylight adjustment. Earlier versions could keep the winter adjustment active.
- If installed, Cold Sweat must be version 2.4 or newer and Weather2 must be version 1.21.0-2.8.6 or newer. Update Arctic Nights on both sides of a multiplayer connection.
- Back up the entire world and configuration before updating. See the [upgrade instructions](README.md#updating-from-123).

### Climate and exploration

- Added optional outdoor climate simulation, weather and temperature integrations, cave temperature profiles, seasonal ground cover and catch-up for snow and ice exposure.
- Added visual snow cover, enabled by default. Pack authors can choose which blocks it covers.
- Expanded optional natural spawn rules, including cold-dependent zombie spawning in upper caves. Packs can allow selected structures inside an exclusion zone and tune the season and world age for natural Weather2 tornadoes.

### Fixes and distribution

- Counting undead mobs no longer requests unloaded terrain to calculate the ground's effect on spawn weight.
- The mod jar now includes the LGPL, GPL and source notice. The build also produces a standalone source archive.
