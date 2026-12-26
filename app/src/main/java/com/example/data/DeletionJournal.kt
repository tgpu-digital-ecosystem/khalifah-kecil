package com.example.data

/**
 * Persistent erase protocol. Every operation is invoked by the single storage writer.
 * The marker contains no child data and is created only after guardian-authorized erase.
 * Any visible marker (including an interrupted AtomicFile sidecar) means erase is pending.
 */
internal class DeletionJournal(
    private val markerExists: () -> Boolean,
    private val commitMarker: () -> Unit,
    private val eraseState: () -> Unit,
    private val stateExists: () -> Boolean,
    private val clearMarker: () -> Unit
) {
    fun isPending(): Boolean = markerExists()

    fun erase() {
        if (!markerExists()) {
            commitMarker()
            check(markerExists()) { "Deletion marker was not persisted" }
        }
        finishPendingErase()
    }

    fun resumeIfPending(): Boolean {
        if (!markerExists()) return false
        finishPendingErase()
        return true
    }

    private fun finishPendingErase() {
        check(markerExists()) { "No committed guardian deletion marker" }
        eraseState()
        check(!stateExists()) { "Local data deletion incomplete" }
        clearMarker()
        check(!markerExists()) { "Deletion marker cleanup incomplete" }
    }
}
