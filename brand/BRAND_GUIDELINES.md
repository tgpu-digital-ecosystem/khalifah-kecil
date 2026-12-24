# KHALIFA WORLD 3.0 — Official Brand Guidelines & Asset Inventory

**Brand Name:** `KHALIFA WORLD` / `عالم خليفة`  
**Tagline:** `Build a Better World.` / `عالم خليفة — نبني عالماً أفضل`  
**Sub-tagline:** `Play. Create. Explore. Grow with Faith.`  
**Parent Ecosystem:** TGPU Digital Ecosystem (`tgpu.my`)  
**Version:** `3.0.0-p0` (`versionCode = 1`)  
**Last Reviewed Commit (founder-cited):** `0e13ff7d55dba4e9da071735aa2ba0295fbbb213` (Android CI `#51640390625` passed)  
**Additional Spend:** RM0

---

## 1. Official Master Brand Identity
- **Approved Heritage Emblem (Preserved Unchanged):** `khalifah-kecil-logo.png` (`1312×1199`, RGBA transparent PNG) — deep emerald & gold pointed dome arch framing a boy in songkok and girl in hijab under a golden crescent & star above an open book. Reused inside Android (`app/src/main/res/drawable/img_tgpu_khalifah_logo.png`) on Splash, Welcome/Onboarding, Character Creator, Parental Math Gate, and About Khalifa World.
- **Game Launcher Emblem:** `app/src/main/res/drawable/ic_khalifa_icon_art.jpg` (`1024×1024`) — domed turquoise cottage with scalloped emerald tiles, golden arch border, glowing crescent lantern, and open arched wooden door revealing a sprouting seedling (growth, stewardship, and *amanah*).

---

## 2. Official Colour System (Verified Match With `Color.kt` & `values/colors.xml`)
| Token | Hex | Usage |
| :--- | :--- | :--- |
| Emerald Deep | `#0F4C3A` | Primary headings, dark lockups, master icon bg |
| Primary Green | `#156E55` | Primary buttons, active navigation, brand accents |
| Turquoise | `#219690` | Cottage dome body, stream highlights, secondary actions |
| Warm Cream | `#FBF7EE` | App canvas, native splash background, light lockups |
| Golden Amber | `#D79B2A` | Icon arch border, highlights, badges, rewards |
| Launcher Icon BG | `#0B4B3A` | Exact corner pixel sample of `ic_khalifa_icon_art.jpg` (zero seam in adaptive icon) |

---

## 3. Official Typography
- **Arabic (`ar`, RTL — exclusive):** Genuine Google Fonts **`Noto Kufi Arabic`** variable TTF (`NotoKufiArabic[wght].ttf`, 1,706 glyphs, `wght` 100–900, `GDEF/GPOS/GSUB` shaping) for API 26+, with official `notofonts/noto-fonts` static Regular/Medium/SemiBold/Bold TTF fallbacks (849 glyphs each) for API 24–25.
  - Body: **Regular 400**
  - Buttons & labels: **Medium 500**
  - Section headings: **SemiBold 600**
  - Main headings: **Bold 700**
  - License: **SIL Open Font License 1.1** (`OFL.txt`, bundled inside APK at `app/src/main/assets/fonts/OFL.txt`).
- **English (`en`) & Bahasa Melayu (`ms`):** `Fredoka` display headings (`app/src/main/res/font/fredoka.ttf`, SIL OFL) + `Noto Kufi Arabic` body/labels (seamlessly renders embedded Arabic greetings/terms offline).

---

## 4. Launcher Icon & Safe-Zone Specification
- **Adaptive Canvas:** `108dp × 108dp`
- **Background Layer:** `@drawable/ic_launcher_background` (solid `#0B4B3A`)
- **Foreground Layer:** `@drawable/ic_launcher_foreground` (`ic_khalifa_icon_art.jpg` scaled to `88dp`, placing the cottage emblem at `~56.7dp` — comfortably inside the `66dp` Material circular safe zone so rounded bottom corners never clip on any launcher mask)
- **Android 13+ Monochrome Layer:** `@drawable/ic_launcher_monochrome` (single-color vector silhouette of the domed cottage, arched doorway, sprouting leaf, and crescent mark centered inside `66dp`)
- **Legacy Density Bitmaps:** `mipmap-{mdpi:48, hdpi:72, xhdpi:96, xxhdpi:144, xxxhdpi:192}` — square (`76%` cottage scale) and true inscribed-circle transparent RGBA round icons (`66%` cottage scale).
- **Native Android 12+ Splash Screen:** `res/values-v31/themes.xml` — `#FBF7EE` Warm Cream background with centered `@drawable/ic_splash_logo` (`160dp`), zero artificial splash delay.

---

## 5. Complete Brand, Store & Game Asset Inventory
| File | Dimensions / Format | Origin & License | Usage |
| :--- | :--- | :--- | :--- |
| `khalifah-kecil-logo.png` | `1312×1199` RGBA PNG | Founder-approved TGPU asset (first-party) | Master heritage logo |
| `brand/logos/khalifa_kecil_master_approved.png` | `1312×1199` RGBA PNG | Exact copy of approved logo | Brand archive |
| `brand/logos/khalifa_kecil_symbol_only.png` | `1335×855` RGBA PNG | Cropped from approved logo | Symbol-only mark |
| `brand/logos/khalifa_world_icon_transparent_1024.png` | `1024×1024` RGBA PNG | Derived from `ic_khalifa_icon_art.jpg` | Transparent game icon master |
| `brand/logos/khalifa_world_icon_emerald_1024.png` | `1024×1024` RGBA PNG | Composited on `#0F4C3A` | Dark icon master |
| `brand/logos/khalifa_world_mark.svg` | `512×512` SVG | First-party vector mark | Scalable cottage emblem |
| `brand/logos/khalifa_world_monochrome.svg` | `108×108` SVG | First-party vector mark | Monochrome reference |
| `brand/logos/khalifa_world_logo_light.png` / `.svg` | `1200×360` PNG / `1200×380` SVG | First-party lockup (Fredoka + Noto Kufi Arabic SVG) | Light backgrounds (`#FBF7EE`) |
| `brand/logos/khalifa_world_logo_dark.png` / `.svg` | `1200×360` PNG / `1200×380` SVG | First-party lockup (Fredoka + Noto Kufi Arabic SVG) | Dark backgrounds (`#0F4C3A`) |
| `brand/play_store/ic_google_play_512.png` | `512×512` RGB PNG | Official Play Store icon | Play Console (NOT uploaded) |
| `brand/play_store/feature_graphic_1024x500.png` | `1024×500` RGB PNG | Composited from real `img_village_hero.jpg` + icon + Fredoka | Promotional banner (NOT a screenshot) |
| `brand/play_store/promo_village_hero_1376x768.jpg` | `1376×768` JPEG | Bundled app illustration (`img_village_hero.jpg`) | Promotional / Welcome hero |
| `brand/play_store/promo_souq_honesty_1376x768.jpg` | `1376×768` JPEG | Bundled app illustration (`img_souq_banner.jpg`) | Promotional / Souq banner |
| `brand/play_store/promo_city_knowledge_1376x768.jpg` | `1376×768` JPEG | Bundled app illustration (`img_knowledge_banner.jpg`) | Promotional / Knowledge banner |
| `app/src/main/res/drawable/img_tgpu_khalifah_logo.png` | `512×468` RGBA PNG | Downscaled from approved `khalifah-kecil-logo.png` | In-app crest & splash |
| `app/src/main/res/drawable/ic_khalifa_icon_art.jpg` | `1024×1024` JPEG | First-party project artwork | Adaptive launcher foreground |
| `app/src/main/res/drawable/ic_launcher_monochrome.xml` | Vector `108dp` | First-party vector drawable | Android 13+ themed icon |
| `app/src/main/java/com/example/ui/components/CharacterRig.kt` | Compose Canvas | First-party procedural vector rig | Customizable characters & NPCs |
| `app/src/main/java/com/example/ui/screens/VillageScreen.kt` | Compose Canvas | First-party procedural 2.5D art | Live playable village |
| `app/src/main/assets/fonts/OFL.txt` | `4,382` B text | Google Fonts / SIL OFL 1.1 | Bundled Arabic font license |

## 6. Genuine Screenshots vs. Promotional Illustrations
- **Promotional Illustrations (Included):** `img_village_hero.jpg`, `img_souq_banner.jpg`, `img_knowledge_banner.jpg`, `feature_graphic_1024x500.png`, `TGPU Khalifah Kecil Digital Ecosystem.png`.
- **Genuine Runtime Android Screenshots:** **NOT generated in this container** because no Android Emulator or ADB is available. Must be captured independently by Dot / ChatGPT on AVD or physical device (launcher icon, splash screen, Welcome/EN/BM/AR, Character Creator, playable Village, 3 mini-games, Passport, Parent Workspace + About).

## 7. Compliance Note
- Zero third-party copyrighted characters, competitor logos, or unlicensed fonts.
- All app icons, fonts, and banners are bundled 100% locally (offline-first, RM0).
- **Nothing uploaded to Google Play; no Firebase projects, cloud services, or paid assets added.**
