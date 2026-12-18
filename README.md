# Arctic Nights

**Minecraft Java Edition 1.21.1 · NeoForge · Java 21**

[Download on CurseForge](https://www.curseforge.com/minecraft/mc-mods/arctic-nights) · [Changes since 1.2.3](CHANGELOG.md) · [Source](https://github.com/judiraal/ArcticNights)

Travel north or south along the Z axis and the sun takes a different path across the sky. A long summer day near the pole can turn into a short window of daylight in winter. Pack makers can also tie biome temperatures, snow, ice and natural spawning to the local climate.

## Main Features

- Latitude-based day/night length and sun position.
- Optional latitude-banded biome temperature during world generation.
- Runtime outdoor climate authority for precipitation, snow and ice behavior, Weather2 visuals, and Cold Sweat outdoor WORLD temperature.
- Datapack-extensible cave temperature profiles that add cold, cool, warm, or hot ambient offsets without changing shared biome tags.
- Optional tag-driven spawn ecology for seasonal and climate-sensitive mob pressure.
- Optional structure-denial belt for packs that want civilization to be absent from specific latitude ranges.
- Optional snow accumulation, full-block snow melt, seasonal vegetation regrowth, and tornado block-grab adjustments.
- Optional world-age and season policy for naturally rolled Weather2 land tornadoes, without suppressing ordinary storms, hail, or operator test summons.
- Config-gated maintenance commands and diagnostics for pack authors.

## Compatibility

Install the same Arctic Nights version on the server and all clients. The mod metadata declares NeoForge 21.1.133 or later. The 1.3.3 upgrade checks used NeoForge 21.1.268.

Optional integrations include Serene Seasons 10.1+, Cold Sweat 2.4+, Weather2 1.21.0-2.8.6+ and Iris 1.8.1+ on the client. Arctic Nights also supports visual snow cover with Sodium. You can play without these mods.

The outdoor climate simulation, spawn rules, structure restrictions, maintenance commands, diagnostics and climate catch-up are disabled by default. Visual snow cover is enabled by default.

## Updating from 1.2.3

Back up the full world, mods and configuration before updating. Try the update on a copy first. Keep `config/arcticnights-common.toml`, especially `circumferenceBlockDistance`, `bandedTemperature` and `useLegacyAlgorithm`. New options are added on first launch.

Check your base and inventories, explore beyond the edge of your old map, then save, quit and reopen the world. With `daysPerSeason=0`, 1.3.3 removes the seasonal daylight adjustment that could previously stay at its winter value. To roll back, restore the complete backup.

## Pack Author Notes

For public packs, keep maintenance commands and diagnostics disabled unless you are actively investigating a world. Tick-rate climate catch-up can make loaded chunks repay missed snow and ice exposure faster by temporarily increasing the random tick speed passed into normal vanilla chunk ticking; tune it with profiling rather than treating the maximum budget as a universal default.

The built-in cave profiles use `#arcticnights:cave_temperature/cold` (-10 C), `cool` (-3 C), `mild_cool` (-2 C), `warm` (+8 C), and `hot` (+12 C). Their offsets are added to the ordinary biome contribution, so latitude and season remain authoritative. Pack datapacks may append cave biomes to these tags; a biome should belong to at most one profile.

When spawn ecology is enabled, entities in `#arcticnights:upper_cave_require_cold` (the vanilla zombie family by default) cannot spawn naturally at enclosed positions from Y32 through Y64 unless the local spawn temperature is freezing or the biome has the dedicated cold cave profile. Open-sky surface positions, caves below Y32, and non-natural structure or spawner encounters retain their existing behavior.

## Building from source

Use the source ZIP for your version or check out the matching release tag (for example, `v1.3.3`). Install a JDK 21 and point `JAVA_HOME` at it. Open the directory containing `gradlew` and `build.gradle`. The first build needs internet access to obtain Gradle, NeoForge and the dependencies listed in [build.gradle](build.gradle).

Run `./gradlew build` on macOS or Linux, or `.\gradlew.bat build` in Windows PowerShell. If your ZIP utility discards executable permissions, run `sh gradlew build` on macOS or Linux.

The build runs the policy and integration checks in `runUnitFixtures` and checks the license files in both archives with `verifyDistribution`. It compiles against NeoForge 21.1.236. The modpack and a Minecraft installation are not required.

| Output for 1.3.3 | Purpose |
|---|---|
| `build/libs/arcticnights-1.21.1-1.3.3.jar` | Install this file in the instance's `mods` directory. |
| `build/distributions/arcticnights-1.21.1-1.3.3-source.zip` | Standalone sources, resources, tests, build scripts and wrapper. |

## License

Copyright © 2025–2026 Judiraal. Arctic Nights is licensed under the GNU Lesser General Public License, version 3 or any later version (`LGPL-3.0-or-later`). See [LICENSE](LICENSE), the incorporated [GNU GPL v3](COPYING) and [NOTICE](NOTICE). The same three files are in the mod jar under `META-INF/`. The Gradle wrapper is distributed under Apache-2.0.

Not an official Minecraft product. Not approved by or associated with Mojang or Microsoft.
