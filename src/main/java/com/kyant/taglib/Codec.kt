package com.kyant.taglib

import java.util.Locale

/**
 * Audio codec resolved from native TagLib audio properties.
 */
public sealed interface Codec {
    /** Native codec name reported by TagLib. */
    public val name: String

    /** MPEG Audio Layer III (MP3). */
    public data object MP3 : Codec {
        override val name: String = "mp3"
    }

    /** Opus. */
    public data object Opus : Codec {
        override val name: String = "opus"
    }

    /** RIFF WAVE (WAV). */
    public data object WAV : Codec {
        override val name: String = "wav"
    }

    /** Free Lossless Audio Codec (FLAC). */
    public data object FLAC : Codec {
        override val name: String = "flac"
    }

    /** Advanced Audio Coding (AAC). */
    public data object AAC : Codec {
        override val name: String = "aac"
    }

    /** Apple Lossless Audio Codec (ALAC). */
    public data object ALAC : Codec {
        override val name: String = "alac"
    }

    /** Ogg Vorbis. */
    public data object Vorbis : Codec {
        override val name: String = "vorbis"
    }

    /** Monkey's Audio (APE). */
    public data object APE : Codec {
        override val name: String = "ape"
    }

    /** Windows Media Audio 1. */
    public data object WMA1 : Codec {
        override val name: String = "wma1"
    }

    /** Windows Media Audio 2 or above. */
    public data object WMA2 : Codec {
        override val name: String = "wma2"
    }

    /** Windows Media Audio 9 Professional. */
    public data object WMA9Pro : Codec {
        override val name: String = "wm9pro"
    }

    /** Windows Media Audio 9 Lossless. */
    public data object WMA9Lossless : Codec {
        override val name: String = "wma9lossless"
    }

    /** DSD Interchange File Format (DSDIFF). */
    public data object DSDIFF : Codec {
        override val name: String = "dsdiff"
    }

    /** DSD Stream File (DSF). */
    public data object DSF : Codec {
        override val name: String = "dsf"
    }

    /** Musepack (MPC). */
    public data object MPC : Codec {
        override val name: String = "mpc"
    }

    /** MPEG audio. */
    public data object MPEG : Codec {
        override val name: String = "mpeg"
    }

    /** ProTracker Module (MOD). */
    public data object MOD : Codec {
        override val name: String = "mod"
    }

    /** Ogg Speex. */
    public data object Speex : Codec {
        override val name: String = "speex"
    }

    /** Audio Interchange File Format (AIFF), mapped from native `"riff"`. */
    public data object AIFF : Codec {
        override val name: String = "riff"
    }

    /** True Audio (TTA). */
    public data object TrueAudio : Codec {
        override val name: String = "trueaudio"
    }

    /** WavPack. */
    public data object WavPack : Codec {
        override val name: String = "wavpack"
    }

    /**
     * An unrecognized or newly introduced native codec, preserving its raw [name].
     */
    public data class Unknown(override val name: String = "Unknown") : Codec

    public companion object {
        private val knownCodecs: Map<String, Codec> = mapOf(
            "mp3" to MP3,
            "opus" to Opus,
            "wav" to WAV,
            "flac" to FLAC,
            "aac" to AAC,
            "alac" to ALAC,
            "vorbis" to Vorbis,
            "ape" to APE,
            "wma1" to WMA1,
            "wma2" to WMA2,
            "wm9pro" to WMA9Pro,
            "wma9pro" to WMA9Pro,
            "wma9lossless" to WMA9Lossless,
            "dsdiff" to DSDIFF,
            "dsf" to DSF,
            "mpc" to MPC,
            "mpeg" to MPEG,
            "mod" to MOD,
            "speex" to Speex,
            "riff" to AIFF,
            "aiff" to AIFF,
            "trueaudio" to TrueAudio,
            "wavpack" to WavPack,
        )

        /**
         * Resolves a native codec string to a known [Codec] or [Unknown] preserving [value].
         */
        @JvmStatic
        public fun fromNativeValue(value: String): Codec =
            knownCodecs[value.lowercase(Locale.ROOT)] ?: Unknown(value)
    }
}
