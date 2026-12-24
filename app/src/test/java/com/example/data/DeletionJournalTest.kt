package com.example.data

import org.junit.Assert.*
import org.junit.Test

class DeletionJournalTest {
    private class FakeFiles {
        var marker = false
        var childRecords = true
        var allowMarkerCommit = true
        var allowErase = true
        var allowMarkerCleanup = true
        var throwDuringErase = false
        val operations = mutableListOf<String>()

        fun journal() = DeletionJournal(
            markerExists = { marker },
            commitMarker = {
                operations += "commit"
                check(allowMarkerCommit)
                marker = true
            },
            eraseState = {
                operations += "erase"
                check(marker)
                if (throwDuringErase) error("simulated interruption")
                if (allowErase) childRecords = false
            },
            stateExists = { childRecords },
            clearMarker = {
                operations += "clear"
                check(!childRecords)
                if (allowMarkerCleanup) marker = false
            }
        )
    }

    @Test fun markerMustBeWrittenBeforeErasing() {
        val files = FakeFiles()
        files.journal().erase()
        assertEquals(listOf("commit", "erase", "clear"), files.operations)
        assertFalse(files.childRecords)
        assertFalse(files.marker)
    }

    @Test fun failedMarkerNeverErasesChildData() {
        val files = FakeFiles().apply { allowMarkerCommit = false }
        assertThrows(IllegalStateException::class.java) { files.journal().erase() }
        assertEquals(listOf("commit"), files.operations)
        assertTrue(files.childRecords)
        assertFalse(files.marker)
    }

    @Test fun restartWithoutMarkerPreservesChildData() {
        val files = FakeFiles()
        assertFalse(files.journal().resumeIfPending())
        assertTrue(files.childRecords)
        assertTrue(files.operations.isEmpty())
    }

    @Test fun afterInterruptedEraseRestartResumesBeforeRecordRead() {
        val files = FakeFiles().apply { throwDuringErase = true }
        assertThrows(IllegalStateException::class.java) { files.journal().erase() }
        assertTrue(files.marker)
        assertTrue(files.childRecords)
        files.throwDuringErase = false
        assertTrue(files.journal().resumeIfPending())
        assertFalse(files.childRecords)
        assertFalse(files.marker)
        assertEquals(listOf("commit", "erase", "erase", "clear"), files.operations)
    }

    @Test fun persistentChildRemnantsPreventMarkerCleanup() {
        val files = FakeFiles().apply { allowErase = false }
        assertThrows(IllegalStateException::class.java) { files.journal().erase() }
        assertTrue(files.marker)
        assertTrue(files.childRecords)
        assertEquals(listOf("commit", "erase"), files.operations)
        files.allowErase = true
        assertTrue(files.journal().resumeIfPending())
        assertFalse(files.marker)
        assertFalse(files.childRecords)
    }

    @Test fun markerCleanupFailureIsNotSuccessAndRetryKeepsDataErased() {
        val files = FakeFiles().apply { allowMarkerCleanup = false }
        assertThrows(IllegalStateException::class.java) { files.journal().erase() }
        assertTrue(files.marker)
        assertFalse(files.childRecords)
        files.allowMarkerCleanup = true
        assertTrue(files.journal().resumeIfPending())
        assertFalse(files.childRecords)
        assertFalse(files.marker)
    }
}
