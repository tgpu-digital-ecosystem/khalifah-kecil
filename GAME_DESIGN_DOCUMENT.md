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
