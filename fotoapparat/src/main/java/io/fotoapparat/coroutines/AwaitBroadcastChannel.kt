package io.fotoapparat.coroutines

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first

/**
 * A StateFlow wrapper that exposes a [getValue] suspend function which will [await] for at least one value.
 * 
 * Modern replacement for deprecated AwaitBroadcastChannel using StateFlow.
 */
internal class AwaitStateFlow<T> {
    private val _stateFlow = MutableStateFlow<T?>(null)
    val stateFlow: StateFlow<T?> = _stateFlow

    /**
     * The current value, or null if not yet set.
     */
    val value: T?
        get() = _stateFlow.value

    /**
     * Updates the value.
     */
    fun setValue(value: T) {
        _stateFlow.value = value
    }

    /**
     * Returns the value, waiting if necessary for a value to be set.
     * This is a suspend function that completes when the value is available.
     */
    suspend fun getValue(): T = stateFlow.first { it != null }!!
}
