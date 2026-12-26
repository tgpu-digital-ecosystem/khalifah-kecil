# KHALIFA World 3.0 — Game Design Document (P0)

## Vision & Core Pillars
- **Promise**: *Build a Better World.* (`Play. Create. Explore. Grow with Faith.`)
- **Age Group**: 6–10 years old (welcoming range 4–12 in profile setup).
- **Tone**: Cozy, sunlit, warm, encouraging, non-shaming, zero dark patterns, zero religious scoring or leaderboards.
- **Offline Bridge**: Every digital region ties directly to a simple, safe real-world family action.

## Core Loop
1. **Create**: Customize a modest, culturally welcoming explorer character.
2. **Care & Build**: Place buildings on the 4×4 isometric village grid, plant & water garden plots, and give water to village animals.
3. **Learn Through Play**: Play three short mini-games (*Garden Guardian*, *Honest Shopkeeper*, *Arabic Treasure Hunt*) to earn playful fictional coins, wood, and seeds.
4. **Real-World Missions**: Pick any of 20 missions across 5 regions, try the safe offline action, and save a gentle reflection to the private Life Skills Passport.
5. **Invent**: Use the Little Inventor Lab sketchpad and 3-idea journal to design solutions to everyday home problems.
6. **Family Reflection**: Parents unlock the gated workspace to switch sibling profiles, add adult observations, adjust break reminders, or pick offline family ideas.

## Visual Direction
- **Palette**: Deep Emerald (`#0F4C3A`), Primary Emerald (`#156E55`), Turquoise (`#219690`), Warm Cream (`#FBF7EE`), Soft Gold (`#D79B2A`), Coral/Sky/Sage pastel accents.
- **Typography**: `Fredoka` for warm EN/BM headings; `Noto Kufi Arabic` for crisp body copy and Arabic RTL typography.
- **Art Style**: Rounded storybook isometric vector village, custom Canvas character renderer, and custom generated hero banners.
- **Comfort & Motion**: Reduced-motion toggle disables avatar bounce; ambient sound defaults to **OFF** to respect differing family preferences.

## Economy (100% Fictional)
- Currencies: Coins (`🪙`), Wood (`🪵`), Seeds (`🌱`), and Badges (`🏅`).
- Zero real-money value, zero in-app purchases, zero loot boxes, zero timers/energy walls.
- Building removal refunds 50% of coins & wood; Home base cannot be accidentally deleted.

## Regions
| Region | Status | Theme |
| --- | --- | --- |
| My KHALIFA Village | P0 Playable | Home, tidiness, cooperation, community gratitude |
| Garden of Amanah | P0 Playable | Planting, animal care, water bridge, recycling |
| Souq of Honesty | P0 Playable | Fair trade, exact change, honest returns, saving |
| City of Knowledge | P0 Playable | Flight, air underwater, levers, historical thinkers |
| Journey of Faith | P0 Draft (Scholar Review Required) | Adab, Shukr, Sabr, Ihsan |
| Ramadan Village | P1 Planned Preview | Seasonal lanterns, sharing, gratitude |
| World of Cultures | P2 Planned Preview | Communities, crafts, heritage |


---

## Amendment: Character Realism, Animation & Living Village (Stage A + Stage B Preview)

### Design Principles Studied (Zero IP Copied)
Benchmarked structural play values from cozy creative simulation games (character attachment, free spatial roaming, gentle environmental motion, instant visual feedback, and non-punishing creativity) while strictly excluding dark patterns, compulsory streaks, artificial scarcity, loot boxes, paid randomized rewards, or social stranger risk.

### Technical Rendering & Animation Decision
| Dimension | Decision & Rationale |
| --- | --- |
| **Rendering Engine** | **Stay on native Jetpack Compose `Canvas`** (single engine; no Godot/Unity migration). Delivers 60fps vector/gradient 2.5D rendering with crisp scaling at any DPI and zero competing engines. |
| **Character Rig (`CharacterRig.kt`)** | Reusable layered articulated human character (~`1 : 3.6` head-to-body stylized proportions for ages 6–10) with radial/linear 3D shading gradients, periodic blinking, layered eyes with iris gradient + specular catchlights, articulated arms/legs, two-tone shoes, backpack straps, flowing hijab/kufi/sun hat, and outfit folds. |
| **Animation System** | Frame-timed kinematics via `withFrameNanos` inside the village (`dt` clamped to `<= 0.05s`) + `rememberInfiniteTransition` inside UI previews. Genuine gameplay states: `IDLE`, `WALK`, `WAVE`, `WATER` (with watering can & droplet arc), `CARE` (with gentle floating hearts), `CELEBRATE` (hop + sparkles). Honors `reducedMotion`. |
| **Controls** | **Walk / Build mode toggle** + intuitive **tap-to-move** across the continuous 4×4 isometric grid + automatic facing flip + walk-target ripple ring + quick emote buttons (`Wave`, `Water`, `Cheer`). |
| **Living World & NPCs** | True painter's-order depth sorting (`buildings + scripted NPCs + animated village cat + player avatar`). Scripted non-AI localized NPCs (*Baker Hakim* & *Auntie Aminah*) share the exact same `CharacterRig` architecture. Evening sky theme illuminates glowing home windows & lantern arches. Animals never suffer or disappear during breaks. |
| **Asset Licensing** | **100% original procedural Kotlin/Compose vector code** — zero third-party sprite sheets, zero trademarked assets, RM0 licensing cost. |
| **Performance** | Zero bitmap decoding overhead for characters/animations, lightweight Canvas draw calls, zero memory spikes on low-RAM Android devices. |
| **Android / Future iOS Portability** | Core rig math and `CharacterConfig` are pure vector coordinates with no Android-only graphics APIs — directly portable to **Compose Multiplatform / iOS** or SwiftUI Canvas in the future. |
| **Offline & Migration** | **100% offline**, zero extra permissions. Existing `CharacterConfig` JSON schema (`khalifa_world_state_v3.json`) is unchanged — **zero progress loss**. |
| **Maintenance Complexity** | Low: single Kotlin codebase (`CharacterRig.kt` shared across HUD, Creator, Passport, NPCs, and Village). |


---

## KHALIFA WORLD 4.0 — AAA World-Class Transformation Design

### 1. Creative Direction & Original Identity
Khalifa World 4.0 establishes an original **Sunlit Islamic Golden Age Oasis** identity inspired by craft principles from world-class titles without copying any copyrighted IP:
- **Environmental Immersion** *(Genshin Impact benchmark)*: Continuous 24-hour Day–Night sky dome (Rose Dawn → Sunlit Day → Golden Dusk → Starlit Lantern Night), arcing sun/crescent moon, twinkling stars, rotating directional cast shadows, twilight window/lantern glow pools, and drifting sun motes, flower petals, and evening fireflies.
- **Civilization & Village Progression** *(Rise of Kingdoms / Anno 1800 benchmark)*: Expansive **6×6 isometric oasis**, 12 buildable structures with **Tier 1 → Tier 2 → Tier 3 architectural upgrades** (extra turrets, gold finials, zellige friezes), 4 distinct resources (**Gold Dinars, Cedar Wood, Glazed Clay, Garden Seeds**), non-competitive **Explorer Levels 1–10** with 10 localized titles, 5 Story Chapters, and 8 Milestone Achievements.
- **Artistic Excellence** *(Monument Valley benchmark)*: Clean sandstone/turquoise/gold geometric harmony (`Rub el Hizb` courtyard mosaic, custom procedural vector iconography in `GameIcons.kt` replacing emoji placeholders, illustrated Oasis Archipelago World Atlas with compass rose & caravan trails).
- **Creative Freedom & Exploration** *(Minecraft benchmark)*: Free 6×6 tap-to-walk exploration with collision steering, smooth follow camera + drag-pan + zoom, 4 interactive branching-choice NPCs (*Baker Hakim*, *Auntie Aminah*, *Scholar Tariq*, *Artisan Bilal*), all 3 roaming animals (*Miso*, *Safi*, *Noor*), and creative building/recoloring/upgrading.

### 2. Core Gameplay Loop (4.0)
1. **Enter Cinematic Portal**: Animated sunlit welcome screen with live waving explorer, instant EN / BM / AR (RTL) switching, and offline-first profile setup.
2. **Explore & Converse**: Walk freely around the 6×6 oasis with collision avoidance; tap villagers with `!` quest indicators for **branching meaningful choices** grounded in verified history (Ibn al-Haytham optics, Al-Jazari water clocks, fair Souq weights) and kindness.
3. **Build, Farm & Upgrade**: Place any of 12 landmarks, tend 4 garden plots, care for all 3 roaming animals, and gather **Glazed Clay + Wood + Dinars** to evolve buildings to Tier 2 & Tier 3.
4. **Master Upgraded Mini-Games**: Play *Garden Guardian* (custom vector garden & river restoration), *Honest Shopkeeper* (live `CharacterRig` customer + tilting brass Balance Scale), and *Arabic Treasure Hunt* (glowing opening brass chest + `Noto Kufi Arabic`).
5. **Travel the World Atlas**: Tap islands across the interactive archipelago map to complete 20 real-world family missions (`Journey of Faith` explicitly preserved as `SCHOLAR_REVIEW_REQUIRED`).

### 3. Technical Architecture & Engine Preservation Decision
- **Engine Decision**: **Retained native Android Kotlin + Jetpack Compose `Canvas` (`withFrameNanos` 60 FPS loop)**. No migration to Unity/Godot was performed (preserving zero-bloat APK size, `com.aistudio.khalifaworld.khtgpu` package identity, 100% offline `khalifa_world_state_v3.json` schema backward compatibility, zero new permissions, and RM0 spend).
- **Cross-Platform Playable Preview**: Added a 100% faithful self-contained HTML5 Canvas 2D vertical slice (`preview/khalifa-world-4-preview.html`) running at 60 FPS on desktop browsers, Honor Pad 10, iPhone, and mid-range Android devices.
- **Device Scalability**: Built-in **Graphics Quality Mode** (`HIGH 60 FPS FX` vs `SMOOTH Battery Saver`) scales zero-GC particle pool caps (`40` → `14`) and DPR clamping for smooth gameplay on older/mid-range Android hardware.

