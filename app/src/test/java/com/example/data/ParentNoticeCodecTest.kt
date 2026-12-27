package com.example.data

import android.content.ContextWrapper
import org.json.JSONObject
import org.junit.Assert.*
import org.junit.Test

class ParentNoticeCodecTest {
    private val repo = LocalGameRepository(ContextWrapper(null))

    @Test fun noticesPreserveLegacyConsentAndProgress() {
        val state = KhalifaAppState(
            hasEnteredWorld = true,
            parentConsentGiven = true,
            language = AppLanguage.AR,
            profiles = listOf(ChildProfile(
                id = "p-default", name = "Falcon", age = 8,
                resources = Resources(coins = 52, wood = 28, xp = 150),
                npcChoices = mapOf("npc_baker" to "share_elder"),
                dayTimeNormalized = 0.82f
            ))
        )
        val modern = JSONObject(repo.encodeStateJson(state))
        assertEquals(4, modern.getInt("schemaVersion"))
        assertEquals(1, modern.getInt("localParentNoticeVersion"))
        val roundTrip = repo.decodeStateJson(modern.toString())
        assertTrue(roundTrip.parentConsentGiven)
        assertEquals(state.activeProfile, roundTrip.activeProfile)
        assertEquals(AppLanguage.AR, roundTrip.language)

        modern.remove("localParentNoticeVersion")
        modern.put("guardianCredentialConsentVersion", 1)
        val legacy = repo.decodeStateJson(modern.toString())
        assertTrue(legacy.parentConsentGiven)
        assertEquals(state.activeProfile, legacy.activeProfile)

        modern.remove("guardianCredentialConsentVersion")
        val unverified = repo.decodeStateJson(modern.toString())
        assertFalse(unverified.parentConsentGiven)
        assertEquals(state.activeProfile, unverified.activeProfile)
    }
}
