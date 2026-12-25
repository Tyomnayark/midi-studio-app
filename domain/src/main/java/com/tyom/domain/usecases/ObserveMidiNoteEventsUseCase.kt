package com.tyom.domain.usecases

import com.tyom.domain.models.MidiNoteEvent
import com.tyom.domain.repository.MIDIRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveMidiNoteEventsUseCase @Inject constructor(
    private val midiRepository: MIDIRepository
) {
    fun execute(): Flow<MidiNoteEvent> = midiRepository.observeMidiNoteEvents()
}
