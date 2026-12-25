package com.tyom.domain.usecases

import com.tyom.domain.repository.MIDIRepository
import javax.inject.Inject

class CheckIsBluetoothEnabledUseCase @Inject constructor(
    private val midiRepository: MIDIRepository
) {
    fun execute(): Boolean = midiRepository.isBluetoothEnabled()
}
