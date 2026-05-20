# EndPortalRenderFix

Fabric mod that forces all six sides of the End Portal to render (vanilla culls some faces).

## Stack

- **Java 21** — language level, targeted via Gradle toolchain
- **Minecraft 26.1.2** (1.21.11) — official Mojang mappings (no explicit `mappings` line; Loom auto-resolves), Fabric Loom 1.16-SNAPSHOT
- **Fabric Loader 0.19.2** — modding framework
- **Fabric API 0.149.1+26.1.2** — common APIs (registry, networking, etc.)
- **Cloth Config 26.1.154** — auto-config screen via `@Config` annotation + Gson serializer
- **ModMenu 18.0.0-beta.1** — config screen entry point in the mods list
- **Gradle 9.5.0** — wrapper at `gradlew`

## Layout

| Path                                     | Contents                                                              |
|------------------------------------------|-----------------------------------------------------------------------|
| `src/main/java/kite/endportalrenderfix/` | Entrypoint `EndPortalRenderFix.java`                                  |
| `.../config/`                            | `ModConfig.java` — Cloth AutoConfig with `enable` toggle              |
| `.../mixin/`                             | `MixinEndPortalBlockEntity` + `MixinEndPortalBlockEntityRenderer`     |
| `.../modmenu/`                           | `ModMenuIntegration.java` — wires config screen to ModMenu            |
| `src/main/resources/`                    | `fabric.mod.json`, mixins config, `lang/` (en_us + zh_cn), `icon.png` |
| `build/`                                 | Gradle build output — generated, don't edit                           |
| `run/`                                   | Minecraft runtime (logs, crashes, saves, config) — not source code    |

## Commands

| Task       | Command                             |
|------------|-------------------------------------|
| Build      | `./gradlew build`                   |
| Run client | `./gradlew runClient` (Fabric Loom) |
| Run server | `./gradlew runServer` (Fabric Loom) |

No test suite: there is no `src/test` tree and no test dependency configured.

## Conventions

- **Package**: `kite.endportalrenderfix` — subpackages for concerns (`config/`, `mixin/`, `modmenu/`)
- **Naming**: PascalCase classes; mixin classes prefixed `Mixin{TargetClass}`
- **Mixin style**: `@Inject` with `cancellable = true`, read config guard at method head
- **Localization**: English (`en_us.json`) + Simplified Chinese (`zh_cn.json`) — mirrored keys
- **Config pattern**: Cloth `@Config` annotation, `GsonConfigSerializer`, toggle-only on `enable`

## Watch out for

- `MixinEndPortalBlockEntityRenderer` targets `AbstractEndPortalBlockEntityRenderer.renderSides` — method signatures differ between official and Yarn mappings; verify after any version bump
- `run/` contains real crash logs and worlds — not part of the mod source, don't commit
- `build/` and `.gradle/` are generated / cached — never edit by hand
