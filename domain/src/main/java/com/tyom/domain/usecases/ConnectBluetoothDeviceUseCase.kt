package com.tyom.domain.usecases

import android.bluetooth.BluetoothDevice
import com.tyom.domain.repository.MIDIRepository
import javax.inject.Inject

class ConnectBluetoothDeviceUseCase @Inject constructor(
    private val midiRepository: MIDIRepository
) {
    suspend fun execute(bluetoothDevice: BluetoothDevice): Boolean {
        return midiRepository.connectBluetoothInstrument(bluetoothDevice)
    }
}