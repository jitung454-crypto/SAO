# SAO Mobs v2.0 (Minecraft 1.21.1 - NeoForge)

## Included Features
1. **Custom 3D Java Entity Models & Textures** (no Blockbench export needed to start):
   - **Frenzy Boar** (`saomobs:frenzy_boar`): Dark-furred, curved-tusked boar model + glowing red-eyed texture.
   - **The Gleam Eyes** (`saomobs:gleam_eyes`): Towering horned blue-scaled demon model + cyan glowing-eyed texture + blue boss bar.
2. **Additional Mobs & Anime Boss Mechanics**:
   - **Ruin Kobold Sentinel** (`saomobs:kobold_sentinel`): Spawns with Iron Axe + Shield.
   - **Illfang the Kobold Lord** (`saomobs:illfang_lord`): Boss bar, starts with Bone Axe & Buckler, **switches to a Nodachi katana** (Netherite Sword) with increased speed & damage below **30% HP**!
3. **SAO Polygon Shatter Death Effect**:
   - All mobs burst into glowing crystalline particles with a glass-shatter sound when killed.

## Build Into a `.jar`
### Option 1: GitHub Actions (Included!)
1. Upload the extracted folder contents to a new GitHub repository.
2. `.github/workflows/build.yml` is already included—GitHub will automatically build it.
3. Open the **Actions** tab and download the **`saomobs-jar`** artifact (`saomobs-2.0.0.jar`).

### Option 2: Local Build
1. Install **Java 21 (JDK 21)** and **Gradle** (or open in **IntelliJ IDEA**).
2. Run `gradle build` and grab `build/libs/saomobs-2.0.0.jar`.

## In-Game Test Commands
- `/summon saomobs:frenzy_boar`
- `/summon saomobs:kobold_sentinel`
- `/summon saomobs:illfang_lord`
- `/summon saomobs:gleam_eyes`
