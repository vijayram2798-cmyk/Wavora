package com.mochyy.mochymusic.playback

import com.mochyy.mochymusic.db.entities.FormatEntity
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class StreamFactsTest {
    @Test
    fun `hi res needs both high sample rate and more than cd bit depth`() {
        assertTrue(StreamFacts.isHiResLossless(96_000, 24))
        assertTrue(StreamFacts.isHiResLossless(48_000, 24))
        assertFalse(StreamFacts.isHiResLossless(48_000, 16))
        assertFalse(StreamFacts.isHiResLossless(44_100, 24))
        assertFalse(StreamFacts.isHiResLossless(192_000, null))
        assertFalse(StreamFacts.isHiResLossless(null, 24))
    }

    @Test
    fun `module stream never borrows youtube bitrate`() {
        val youtube = FormatEntity(
            id = "song",
            itag = 251,
            mimeType = "audio/webm",
            codecs = "opus",
            bitrate = 160_000,
            sampleRate = 48_000,
            contentLength = 0L,
            loudnessDb = null,
            playbackUrl = null,
        )
        val module = StreamFacts(codec = "FLAC", sampleRate = 96_000, fromModule = true)
        assertEquals("FLAC · 96.0 kHz", module.describe(youtube))
    }

    @Test
    fun `youtube stream can still show its own bitrate`() {
        val youtube = FormatEntity(
            id = "song",
            itag = 251,
            mimeType = "audio/webm",
            codecs = "opus",
            bitrate = 160_000,
            sampleRate = 48_000,
            contentLength = 0L,
            loudnessDb = null,
            playbackUrl = null,
        )
        assertEquals("OPUS · 160 kbps", StreamFacts(codec = "OPUS", sampleRate = 48_000).describe(youtube))
    }
}
