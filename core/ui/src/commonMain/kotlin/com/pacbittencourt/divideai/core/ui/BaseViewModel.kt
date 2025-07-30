package com.pacbittencourt.divideai.core.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

abstract class BaseViewModel<Action : UiAction, State : UiState, Effect : UiEffect> : ViewModel() {
    private val initialState: State by lazy { createInitialState() }

    private val _state: MutableStateFlow<State> = MutableStateFlow(initialState)
    val state =
        _state
            .onStart {
                observeData()
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000L),
                initialValue = _state.value,
            )

    private val _effect: Channel<Effect> = Channel()
    val effect = _effect.receiveAsFlow()

    protected abstract fun handleAction(action: Action)

    abstract fun createInitialState(): State

    open fun observeData() {
        // To be implement as needed
    }

    protected fun setState(reduce: State.() -> State) {
        val newState = _state.value.reduce()
        _state.update { newState }
    }

    protected fun setEffect(builder: () -> Effect) {
        val effectValue = builder()
        viewModelScope.launch { _effect.send(effectValue) }
    }

    fun setAction(action: Action) {
        handleAction(action)
    }
}
