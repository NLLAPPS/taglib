package com.kyant.taglib

/**
 * AudioProperties contains information about the audio properties of a file.
 *
 * @property length Length in milliseconds
 * @property bitrate Bitrate in kbps
 * @property sampleRate Sample rate in Hz
 * @property channels Number of channels
 * @property codec Audio codec
 */
public data class AudioProperties(
    val length: Int,
    val bitrate: Int,
    val sampleRate: Int,
    val channels: Int,
    val codec: Codec,
) {
    @Suppress("unused")
    private constructor(
        length: Int,
        bitrate: Int,
        sampleRate: Int,
        channels: Int,
        codec: String,
    ) : this(
        length = length,
        bitrate = bitrate,
        sampleRate = sampleRate,
        channels = channels,
        codec = Codec.fromNativeValue(codec),
    )
}
