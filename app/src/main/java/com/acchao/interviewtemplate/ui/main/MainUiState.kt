package com.acchao.interviewtemplate.ui.main

import com.acchao.interviewtemplate.data.Item

/** The three states the example screen can be in. */
sealed interface MainUiState {
    data object Loading : MainUiState
    data class Success(val items: List<Item>) : MainUiState
    data class Error(val message: String) : MainUiState
}
