package com.tyom.domain.repository

import android.bluetooth.BluetoothDevice
import android.media.midi.MidiDeviceInfo
import com.tyom.domain.models.Instrument
import com.tyom.domain.models.MidiNoteEvent
import kotlinx.coroutines.flow.Flow

interface MIDIRepository {
    suspend fun checkHaveConnectedInstrumentBluetooth(): Instrument?

    suspend fun checkHaveConnectedInstrumentMidi(): Instrument?

    suspend fun scanBluetoothInstruments(): List<BluetoothDevice?>

    suspend fun scanMidiInstruments(): List<MidiDeviceInfo?>

    suspend fun connectBluetoothInstrument(bluetoothDevice: BluetoothDevice): Boolean

    suspend fun connectMidiInstrument(midiDeviceInfo: MidiDeviceInfo): Boolean

    fun isBluetoothEnabled(): Boolean

    suspend fun addInstrumentBluetoothToPreferences(instrument: Instrument)

    suspend fun addInstrumentMidiToPreferences(instrument: Instrument)

    fun observeMidiNoteEvents(): Flow<MidiNoteEvent>

}