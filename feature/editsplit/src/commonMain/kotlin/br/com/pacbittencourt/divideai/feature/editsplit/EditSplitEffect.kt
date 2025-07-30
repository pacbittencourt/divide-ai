package br.com.pacbittencourt.divideai.feature.editsplit

import com.pacbittencourt.divideai.core.ui.UiEffect

sealed interface EditSplitEffect : UiEffect {
    data object NavigateUp : EditSplitEffect
}