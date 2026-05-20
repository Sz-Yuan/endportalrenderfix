# EndPortalRenderFix

Fabric mod that forces all six sides of the End Portal to render (vanilla culls some faces).

## Stack

- **Java 25** — language level, targeted via Gradle toolchain
- **Minecraft 26.1.2** (1.21.11) — no explicit `mappings` line; Loom auto-resolves official Mojang mappings, Fabric Loom 1.16-SNAPSHOT
- **Fabric Loader 0.19.2** — modding framework
- **Fabric API 0.149.1+26.1.2** — common APIs
- **Cloth Config 26.1.154** — auto-config screen via `@Config` + `GsonConfigSerializer`
- **ModMenu 18.0.0-beta.1** — config screen entry point
- **Gradle 9.5.0** — wrapper at `gradlew`

## Layout

| Path                                     | Contents                                                                                   |
|------------------------------------------|--------------------------------------------------------------------------------------------|
| `src/main/java/kite/endportalrenderfix/` | Entrypoint `EndPortalRenderFix.java`                                                       |
| `.../config/`                            | `ModConfig.java` — Cloth AutoConfig with enable toggle                                     |
| `.../mixin/`                             | `MixinEndPortalBlockEntity.java` — injects into `TheEndPortalBlockEntity.shouldRenderFace` |
| `.../modmenu/`                           | `ModMenuIntegration.java` — wires config screen to ModMenu                                 |
| `src/main/resources/`                    | fabric.mod.json, mixins config, lang (en_us + zh_cn), icon                                 |
| `build/`                                 | Gradle build output — generated, don't edit                                                |
| `run/`                                   | Minecraft runtime (logs, crashes, saves, config) — not source code                         |

## Commands

| Task                         | Command                                                                  |
|------------------------------|--------------------------------------------------------------------------|
| Build                        | `./gradlew build`                                                        |
| Run client                   | `./gradlew runClient`                                                    |
| Run server                   | `./gradlew runServer`                                                    |
| Decompile Minecraft sources  | `./gradlew genSources` — outputs to `.gradle/loom-cache/minecraftMaven/` |
| View class/method signatures | `javap -cp .gradle/loom-cache/.../minecraft-merged.jar <class>`          |

No test suite: no `src/test` tree, no test dependency.

## Conventions

- **Package**: `kite.endportalrenderfix` — subpackages for concerns (`config/`, `mixin/`, `modmenu/`)
- **Naming**: PascalCase classes; mixin classes prefixed `Mixin{TargetClass}`
- **Mixin style**: `@Inject` with `cancellable = true`, config guard at method head
- **Mixin targets use official Mojang names**: `net.minecraft.world.level.block.entity.TheEndPortalBlockEntity`, `net.minecraft.core.Direction`, `shouldRenderFace`
- **Localization**: English + Simplified Chinese — mirrored keys
- **Config pattern**: Cloth `@Config` annotation, `GsonConfigSerializer`, single `enable` toggle

## Watch out for

- Mixin targets `TheEndPortalBlockEntity#shouldRenderFace` — if Mojang renames this method in a future version, the mixin breaks
- `run/` contains real crash logs and worlds — not part of the mod source, don't commit
- `build/` and `.gradle/` are generated / cached — never edit by hand
- `genSources` produces a jar, not loose files; use `jar xf ...jar` to extract if you need flat files
