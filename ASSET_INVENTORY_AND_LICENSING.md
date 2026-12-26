# KHALIFA WORLD 4.0 — Asset Inventory & Licensing Record

**Studio**: TGPU Innovator Labs  
**Release Branch**: `feat/khalifa-world-4.0` (`4.0.0-alpha`)  
**Additional Licensing Spend**: **RM0** (100% original procedural code, founder-approved heritage artwork, and SIL OFL 1.1 open-licensed typography)

---

## 1. Brand & Heritage Identity Assets

| Asset Path | Dimensions / Format | Origin & Ownership | License / Status |
| --- | --- | --- | --- |
| `khalifah-kecil-logo.png` | `1312×1199` RGBA PNG | Official TGPU Khalifah Kecil master heritage logo | TGPU Proprietary — Founder Approved |
| `brand/logos/khalifa_kecil_symbol_only.png` | Transparent RGBA PNG | Extracted heritage emblem (arch, crescent/star, silhouettes, open book) | TGPU Proprietary — Founder Approved |
| `app/src/main/res/drawable/ic_heritage_emblem_foreground.png` | `512×512` RGBA PNG | Generated cleanly from `khalifa_kecil_symbol_only.png` (62% safe-zone scale) | TGPU Proprietary — Launcher Foreground Fix |
| `app/src/main/res/mipmap-{mdpi..xxxhdpi}/ic_launcher*.png` | `48px`–`192px` RGBA PNG | Regenerated from official heritage emblem on `#FBF7EE` cream | TGPU Proprietary — Founder Approved |
| `brand/play_store/ic_google_play_512.png` | `512×512` RGBA PNG | Official Play Store icon matching heritage launcher icon | TGPU Proprietary — Founder Approved |
| `app/src/main/res/drawable/img_tgpu_khalifah_logo.png` | RGBA PNG | In-app brand badge & native Android 12+ splash crest | TGPU Proprietary — Founder Approved |

> **Audit Note (Launcher Icon Correction)**: Previous `v3.0` builds accidentally referenced `ic_khalifa_icon_art.jpg` (cottage artwork) inside `ic_launcher_foreground.xml`. In `v4.0`, `ic_launcher_foreground.xml` and all legacy/round mipmaps are strictly wired to the official approved TGPU heritage emblem, enforced automatically by `.github/workflows/android-ci.yml`.

---

## 2. Environmental & Promotional Artwork

| Asset Path | Format | Usage | License |
| --- | --- | --- | --- |
| `app/src/main/res/drawable/img_village_hero.jpg` | `1376×768` JPEG | Cinematic Welcome Portal & Garden Guardian card | TGPU Original (Preserved) |
| `app/src/main/res/drawable/img_souq_banner.jpg` | `1376×768` JPEG | Souq of Honesty mini-game card | TGPU Original (Preserved) |
| `app/src/main/res/drawable/img_knowledge_banner.jpg` | `1376×768` JPEG | Arabic Treasure Hunt / City of Knowledge card | TGPU Original (Preserved) |
| `brand/play_store/feature_graphic_1024x500.png` | `1024×500` PNG | Google Play Store feature graphic | TGPU Original (Preserved) |

---

## 3. Original Procedural Vector & Canvas Game Art (Zero Copyrighted Assets)

All in-game characters, buildings, landscapes, particles, icons, and mini-game visual stages are rendered via **100% original Kotlin/Jetpack Compose `Canvas` and HTML5 Canvas 2D procedural code** (zero third-party sprite sheets, zero trademarked characters, zero external CDN textures):

- **Articulated Human Character Rig** (`app/src/main/java/com/example/ui/components/CharacterRig.kt`): Stylized 1:3.6 proportions, radial 3D face shading, blinking eyes, modest cultural garments (Tunic, Modest Robe, Explorer Vest, Traditional Kurta), Hijab / Kufi / Sun Hat, animations (`IDLE`, `WALK`, `WAVE`, `WATER`, `CARE`, `CELEBRATE`).
- **Custom Game Iconography** (`app/src/main/java/com/example/ui/components/GameIcons.kt`): Stamped Gold Dinar Coin (`Rub el Hizb` star), Cedar Timber bundle, Glazed Clay Brick, Emerald Twin-Leaf Seed, Explorer Star, and 12 Miniature Isometric Architectural Building Icons.
- **6×6 Isometric Oasis & Architectural Renderer** (`VillageScreen.kt` + `VillageEngine.kt`): 12 Islamic Golden Age structures with Tier 1–3 visual upgrades, zellige friezes, dynamic sun-angle cast shadows, twilight lantern glow pools, arcing Sun/Crescent Moon, twinkling stars, turquoise oasis canal with footbridge, zero-GC atmospheric particle pool (sun motes, petals, night fireflies, build dust, harvest stars), 4 NPCs, and 3 animated animals (Miso, Safi, Noor).
- **Interactive Oasis Archipelago Atlas** (`WorldMapScreen.kt`): Animated turquoise ocean waves, brass compass rose, golden dashed caravan trails, 7 architectural island landmarks, and mastery stars.
- **Mini-Game Visual Stages**: Custom Canvas soil/bloom/river/Miso tiles (`GardenGuardianScreen.kt`), dynamic tilting brass Balance Scale + live customer rig (`HonestShopkeeperScreen.kt`), and glowing opening brass Treasure Chest (`ArabicTreasureHuntScreen.kt`).

---

## 4. Typography Assets

| Asset Path | Glyphs / Specs | License |
| --- | --- | --- |
| `app/src/main/res/font/noto_kufi_arabic_variable.ttf` | `434,204 B`, `1,706` glyphs, `wght 100..900`, full Arabic + Extended + GDEF/GPOS/GSUB | **SIL Open Font License 1.1** (`OFL.txt`, bundled in `assets/fonts/OFL.txt`) |
| `app/src/main/res/font/noto_kufi_arabic_{regular,medium,semibold,bold}.ttf` | API 24–25 static fallbacks (`849` glyphs each) | **SIL Open Font License 1.1** |
| `app/src/main/res/font/fredoka.ttf` | EN/BM friendly display headings | **SIL Open Font License 1.1** |

---

## 5. Audio Assets (100% Procedural PCM — Zero Licensed Tracks)

- **`app/src/main/java/com/example/audio/SoundEffects.kt`** (Android `AudioTrack` 22.05 kHz 16-bit mono) & **WebAudio API** (HTML5 preview):
  - Multi-harmonic synthesized SFX: tap pop, footsteps, wooden/sandstone build thud, upgrade fanfare, coin clink, water droplet splash, chest unlock arpeggio, mission chime, level-up chord, gentle hint.
  - **Nature-Only Ambient Soundscape** (filtered pink-noise oasis breeze + soft brook murmur): **OFF by default** to respect culturally appropriate family audio preferences. Zero background music loops; zero religious recitation used as reward SFX.
