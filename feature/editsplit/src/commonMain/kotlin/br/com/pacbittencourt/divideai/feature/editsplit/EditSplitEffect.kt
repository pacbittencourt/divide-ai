package br.com.pacbittencourt.divideai.feature.editsplit

import com.pacbittencourt.divideai.core.ui.UiEffect

sealed interface EditSplitEffect : UiEffect {
    data class NavigateToSplitDetails(val id: Int) : EditSplitEffect
    data object NavigateUp : EditSplitEffect
}