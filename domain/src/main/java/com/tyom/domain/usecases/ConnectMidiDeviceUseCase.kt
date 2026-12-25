package com.tyom.domain.usecases

import android.media.midi.MidiDeviceInfo
import com.tyom.domain.repository.MIDIRepository
import javax.inject.Inject

class ConnectMidiDeviceUseCase @Inject constructor(
    private val midiRepository: MIDIRepository
) {
    suspend fun execute(midiDeviceInfo: MidiDeviceInfo): Boolean =
        midiRepository.connectMidiInstrument(midiDeviceInfo)

}