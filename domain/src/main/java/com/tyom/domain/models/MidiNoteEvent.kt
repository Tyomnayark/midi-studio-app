package com.tyom.domain.models

data class MidiNoteEvent(
    val status: Int,
    val note: Int,
    val velocity: Int,
    val timestamp: Long
)
