"""Source regression assertions (not device/runtime tests)."""
from pathlib import Path
import unittest
import xml.etree.ElementTree as ET
ROOT = Path(__file__).resolve().parents[1]
SRC = ROOT / "app/src/main"
BASE = SRC / "java/com/example"

def read(name):
    return (BASE / name).read_text()

class ChildPrivacySourceTests(unittest.TestCase):
    def test_no_outbound_child_data_intents(self):
        src = "\n".join(p.read_text() for p in SRC.rglob("*.kt"))
        for unsafe in ("ACTION_SEND", "EXTRA_TEXT", "createChooser", "buildExportJson", "buildPassportSummary", "passport_share", "parent_export_json", "ParentalMathGate"):
            self.assertNotIn(unsafe, src)

    def test_guardian_auth_uses_android_credential_and_fails_closed(self):
        gate = read("ui/screens/GuardianCredentialGate.kt")
        self.assertIn("keyguard?.isDeviceSecure == true", gate)
        self.assertIn("createConfirmDeviceCredentialIntent", gate)
        self.assertIn("result.resultCode == Activity.RESULT_OK && action.isNotEmpty()", gate)
        self.assertIn("if (intent == null)", gate)
        self.assertIn("does not verify your age or identity", gate)
        self.assertNotIn(".random()", gate)
        parent = read("ui/screens/ParentWorkspaceScreen.kt")
        self.assertIn("Lifecycle.Event.ON_STOP) unlocked = false", parent)
        self.assertIn("if (!unlocked)", parent)

    def test_guardian_consent_precedes_new_profile_storage(self):
        vm = read("ui/KhalifaViewModel.kt")
        main = read("MainActivity.kt")
        repository = read("data/LocalGameRepository.kt")
        self.assertIn("!ready || !state.parentConsentGiven", main)
        self.assertIn("loaded.hasEnteredWorld && loaded.parentConsentGiven", vm)
        self.assertIn("if (!_ready.value || deleting || !_state.value.parentConsentGiven) return", vm)
        self.assertIn("persist && next.parentConsentGiven", vm)
        self.assertIn('root.optInt("guardianCredentialConsentVersion", 0) == 1', repository)
        self.assertIn("check(state.parentConsentGiven)", repository)
        self.assertIn("if (_state.value.hasEnteredWorld) _currentScreen.value = AppScreen.VILLAGE", vm)

    def test_parent_notice_only_on_empty_setup_and_sensitive_gate_retained(self):
        vm = read("ui/KhalifaViewModel.kt")
        main = read("MainActivity.kt")
        gate = read("ui/screens/GuardianCredentialGate.kt")
        repo = read("data/LocalGameRepository.kt")
        welcome = read("ui/screens/WelcomeScreen.kt")
        self.assertIn("!state.parentConsentGiven && !repository.hasStoredRecords()", vm)
        self.assertIn("if (!_freshLocalSetup.value) return", vm)
        self.assertIn("} else if (freshLocalSetup) {", main)
        self.assertIn("onContinue = vm::acknowledgeFreshLocalSetup", main)
        self.assertIn("onUnlocked = vm::confirmGuardianConsent", main)
        self.assertIn('root.optInt("localParentNoticeVersion", 0) == 1 || root.optInt("guardianCredentialConsentVersion", 0) == 1', repo)
        self.assertIn('root.put("localParentNoticeVersion", 1)', repo)
        self.assertIn("fun ParentLocalNotice(", gate)
        self.assertIn('modifier = Modifier.testTag("parent_local_notice_continue")', gate)
        self.assertIn('ifEmpty { "Explorer" }', vm)
        self.assertIn("Explorer nickname (optional)", welcome)
        self.assertIn('initialName = if (state.hasEnteredWorld) activeProfile.name else ""', main)
        # Ordinary play has no authentication call. Existing settings and erase retain device gate.
        self.assertNotIn("authenticate(", welcome)
        parent = read("ui/screens/ParentWorkspaceScreen.kt")
        self.assertIn("GuardianCredentialGate(", parent)
        self.assertIn("onDeleteExisting?.invoke()", gate)

    def test_ordered_writes_and_erase_verification(self):
        vm = read("ui/KhalifaViewModel.kt")
        repo = read("data/LocalGameRepository.kt")
        self.assertEqual(vm.count("repository.saveState("), 1)
        self.assertEqual(vm.count("repository.deleteAllData("), 1)
        self.assertIn("for (command in storageCommands)", vm)
        self.assertIn("if (!_ready.value || deleting) return", vm)
        self.assertIn("deleting = true\n        check(storageCommands.trySend(StorageCommand.Delete).isSuccess)", vm)
        self.assertIn("AtomicFile(file).delete()", repo)
        self.assertIn('File(file.path + ".bak")', repo)
        self.assertIn('File(file.path + ".new")', repo)
        self.assertIn("check(!anyAtomicRemnants(file))", repo)
        self.assertIn("throw error", repo)

    def test_durable_marker_ordering_and_restart(self):
        vm = read("ui/KhalifaViewModel.kt")
        repo = read("data/LocalGameRepository.kt")
        journal = read("data/DeletionJournal.kt")
        erase = journal.split("fun erase()", 1)[1].split("fun resumeIfPending()", 1)[0]
        self.assertLess(erase.index("commitMarker()"), erase.index("finishPendingErase()"))
        finish = journal.split("private fun finishPendingErase()", 1)[1]
        markers = ["check(markerExists())", "eraseState()", "check(!stateExists())", "clearMarker()", "check(!markerExists())"]
        offsets = [finish.index(m) for m in markers]
        self.assertEqual(offsets, sorted(offsets))
        load = repo.split("suspend fun loadState()", 1)[1].split("suspend fun saveState(", 1)[0]
        self.assertLess(load.index("deletionJournal.resumeIfPending()"), load.index("decodeState("))
        self.assertNotIn("catch (_: Exception)", load)
        self.assertIn("check(!deletionJournal.isPending())", repo)
        self.assertIn("atomic.readFully().contentEquals(expected)", repo)
        self.assertIn("deletionBlocked = true", vm)
        self.assertIn("if (!_ready.value || deleting || deletionBlocked) return", vm)
        self.assertIn("deletionJournal.erase()", repo)
        self.assertIn("markerExists = { anyAtomicRemnants(deletionMarkerFile) }", repo)

    def test_source_manifest_no_permissions_or_backup(self):
        root = ET.parse(SRC / "AndroidManifest.xml").getroot()
        ns = "{http://schemas.android.com/apk/res/android}"
        self.assertEqual(root.findall("uses-permission"), [])
        self.assertEqual(root.find("application").get(ns + "allowBackup"), "false")
        self.assertEqual(len(root.findall("application/activity")), 1)
        self.assertEqual(len(root.findall("application/provider")), 0)
        self.assertEqual(len(root.findall("application/service")), 0)

    def test_release_signer_not_debug_and_partial_config_rejected(self):
        gradle = (ROOT / "app/build.gradle.kts").read_text()
        release = gradle.split("release {", 1)[1].split("compileOptions", 1)[0]
        self.assertNotIn('getByName("debugConfig")', release)
        self.assertIn('if (uploadKeyComplete) signingConfigs.getByName("uploadRelease") else null', release)
        self.assertIn("require(!uploadKeyPresent || uploadKeyComplete)", gradle)

    def test_draft_faith_missions_fail_closed_in_ui_and_mutators(self):
        models = read("data/Models.kt")
        catalog = read("data/GameCatalog.kt")
        vm = read("ui/KhalifaViewModel.kt")
        atlas = read("ui/screens/WorldMapScreen.kt")
        parent = read("ui/screens/ParentWorkspaceScreen.kt")
        self.assertIn("mission.region != WorldRegion.JOURNEY_OF_FAITH", models)
        self.assertIn("mission.reviewStatus == ReviewStatus.REVIEWED_EDUCATIONAL", models)
        self.assertEqual(catalog.count("region = WorldRegion.JOURNEY_OF_FAITH"), 4)
        self.assertEqual(catalog.count("reviewStatus = ReviewStatus.SCHOLAR_REVIEW_REQUIRED"), 4)
        for name in ("openMission", "completeMission"):
            body = vm.split("fun " + name + "(", 1)[1].split("\n    fun ", 1)[0]
            self.assertIn("!isMissionPlayable(mission)", body)
            self.assertIn("|| !_state.value.parentConsentGiven", body)
        self.assertIn("activeMission != null && isMissionPlayable(activeMission)", atlas)
        self.assertIn(".clickable(enabled = !needsScholar, onClick = onClick)", atlas)
        self.assertIn("else mission.prompt.get(language)", atlas)
        self.assertIn("GameCatalog.missions.none { it.id == missionId && isMissionPlayable(it) }", vm)
        self.assertIn("val playableMissionRecords", parent)

    def test_state_file_and_v4_persistence_fields_preserved(self):
        repo = read("data/LocalGameRepository.kt")
        self.assertIn('"khalifa_world_state_v3.json"', repo)
        self.assertIn('root.put("schemaVersion", 4)', repo)
        for field in ("profiles", "npcChoices", "dayTimeNormalized", "autoDayCycle", "clay", "xp", "achievements", "completedQuests", "qualityMode", "missionRecords"):
            self.assertIn('"' + field + '"', repo)

    def test_passport_and_game_routes_retained(self):
        main = read("MainActivity.kt")
        for screen in ("VillageScreen", "WorldMapScreen", "MiniGamesScreen", "PassportScreen", "InventorLabScreen", "WelcomeScreen"):
            self.assertIn(screen + "(", main)
        self.assertIn("onSaveQuickNote = vm::saveQuickNote", main)

if __name__ == "__main__":
    unittest.main(verbosity=2)
