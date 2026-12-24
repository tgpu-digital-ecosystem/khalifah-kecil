# KHALIFA World 3.0 — Verification & Test Evidence

## Environment Disclosure
- **Container Limitation**: No Android Emulator, physical device, or `adb` is available inside this cloud build environment.
- **Screenshots / Video**: **Not generated** inside the container because no runtime emulator is accessible.
- **Verification Scope Executed**:
  1. Gradle Kotlin DSL compilation & resource packaging via `compile_applet`: **PASSED** (`app/build/outputs/apk/debug/app-debug.apk`, `22 MB`).
  2. Debug APK SHA-256 checksum: `c342c07dc52a4173489539dd11eba5f9708ab907e05016c1dc8361b9d95f0664`.

## Manual Device / Emulator QA Checklist (To Execute on Honor Pad 10 / Pixel AVD)
- [ ] **First Launch & Onboarding**: App launches cleanly edge-to-edge; switching EN → BM → AR immediately switches typography (`Noto Kufi Arabic`) and mirrors layout to **RTL**.
- [ ] **My KHALIFA Village**: Place building on empty tile (deducts coins/wood), tap existing tile to recolor, clear non-home building (50% refund), Home cannot be removed, cycle sky theme, plant/water/harvest all 4 garden plots, care for all 3 animals.
- [ ] **Character Creator**: Change skin tone, hair, expression, outfit style (modest robe/kurta/vest), hijab/kufi/sun hat, backpack, accessory; save and verify avatar updates in Village HUD and Passport.
- [ ] **Garden Guardian Mini-Game**: Plant & water soil tiles to bloom, recycle 3 river litter items, give water to Miso; confirm reward adds once and Play Again resets cleanly.
- [ ] **Honest Shopkeeper Mini-Game**: Calculate total, tap `+1/+2/+5/+10` coin buttons, verify gentle hint on wrong amount, confirm extra bonus on honest overpay return round.
- [ ] **Arabic Treasure Hunt**: Open treasure chests, verify large `Noto Kufi Arabic` script + key letter highlight + transliteration, verify gentle retry hint and reward on match.
- [ ] **World Map & 20 Missions**: Browse all 5 playable regions (4 missions each = 20) + 2 locked P1/P2 previews; verify `Journey of Faith` shows `Pending scholar review` badge; complete a mission and confirm reflection + badge appear in Passport.
- [ ] **Life Skills Passport & Inventor Lab**: Save quick goal note, tap Share Summary (verifies `ACTION_SEND` chooser), draw on Inventor sketchpad with finger, change color, clear sketch, save 3-idea invention.
- [ ] **Parent & Guardian Workspace**: Confirm math gate blocks wrong answer and unlocks on correct multiplication; add/switch sibling profile; adjust playtime slider; toggle SFX/ambient/reduced motion; test chime; save adult observation; trigger JSON export; test two-step Delete All Local Data reset.
- [ ] **Persistence & Cold Restart**: Force-close app and reopen; verify language, child profile, village buildings, crops, completed missions, and inventions persist intact offline.
- [ ] **Accessibility**: Verify all touch targets >= 48dp, TalkBack reads key icons/buttons, font scaling at 130% does not clip primary text, adaptive `NavigationRail` renders on tablet landscape (>= 680dp width).


---

## Amendment QA Additions (Character Realism & Living Village)
- [ ] **Articulated Character Rig**: Verify stylized 1:3.6 proportions, soft shading, blinking, eyes, shoes, backpack straps, modest robe/kurta/vest, hijab/kufi/sun hat in HUD, Creator, Passport, and Village.
- [ ] **Creator Live Animation Preview**: Test `Idle`, `Walk`, `Wave`, `Water`, `Cheer`, and Facing Flip chips on `CharacterCreatorScreen`.
- [ ] **Walkable Village Tap-to-Move**: Confirm default `Walk` mode moves avatar smoothly with `WALK` limb swing, ripple ring, automatic facing flip, and painter's-order depth sorting behind/in front of buildings.
- [ ] **Scripted NPCs & Critter**: Tap *Baker Hakim* and *Auntie Aminah* to trigger localized non-AI speech bubbles (EN/BM/AR); tap strolling kitten to walk over and care for it.
- [ ] **Emotes & Evening Glow**: Tap `Wave`, `Water`, `Cheer` emote buttons; cycle sky light to Evening mode and verify glowing home window & lantern arch halo.
- [ ] **Passport Parental Share Gate**: Confirm tapping `Share Summary` opens parental math gate dialog, rejects wrong answer, and launches `Intent.ACTION_SEND` only after correct multiplication.
- [ ] **Reduced Motion**: Enable Reduced Motion in Parent Space and confirm character bobbing, cloud drift, tree sway, and walking loop oscillations pause smoothly.


---

## Latest Build & Static Verification Record
- **Compile Result**: `compile_applet` **PASSED** (incremental build succeeded in ~21s).
- **APK Path**: `app/build/outputs/apk/debug/app-debug.apk`
- **APK Size**: `22,411,957` bytes
- **APK SHA-256**: `5398115f4d4a47809d4bee13beb33e452766bf0af16d6cf8854e00ac04683c0c`
- **apksigner Verification**: `CN=Android Debug, O=Android, C=US` (`SHA-256: e9c1a535bbdeb2b9e070d2cb0c9f657077b3fe5ce95067677c505d40880c8b25`, `SHA-1: 363bde4f662783e5faae55d0fec9669163a5aaf2`)
- **Manifest Permission Audit**: `PERMISSION_AUDIT_PASS` (0 dangerous/network/advertising permissions).
- **Village Visual & Link Polish**: Viewport elevated to `408.dp` with rolling pastel hills + direct building-to-minigame jump shortcuts (`BAKERY_STALL` → *Honest Shopkeeper*, `GARDEN_BED`/`FLOWER_PATCH` → *Garden Guardian*, `LIBRARY_NOOK`/`LANTERN_ARCH` → *Arabic Treasure Hunt*).
- **Runtime / Virtual-Device Testing**: Still **NOT executed** in this container (no emulator, AVD, or `adb` available). No screenshots, screen recordings, or FPS measurements are claimed.
