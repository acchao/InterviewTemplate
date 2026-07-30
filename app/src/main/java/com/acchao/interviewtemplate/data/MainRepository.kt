package com.acchao.interviewtemplate.data

import kotlinx.coroutines.delay

/**
 * Repository abstraction the UI layer depends on. Defined as an interface so it
 * can be swapped for a fake in tests (see `MainViewModelTest`).
 */
interface MainRepository {
    suspend fun getItems(): List<Item>
}

/**
 * Default implementation. Returns sample data after a simulated delay so the
 * example runs without a live backend. To go live, inject [ItemApi] here and
 * return `api.getItems()`.
 */
class DefaultMainRepository : MainRepository {
    override suspend fun getItems(): List<Item> {
        delay(400) // simulate a network round-trip
        return SAMPLE_ITEMS
    }

    companion object {
        private val SAMPLE_ITEMS = listOf(
            Item(1, "Welcome", "This list is served by MainRepository."),
            Item(2, "State", "MainViewModel exposes it as a StateFlow<MainUiState>."),
            Item(3, "UI", "MainScreen renders loading, success, and error states."),
            Item(4, "Test", "MainViewModelTest verifies the success path with a fake.")
        )
    }
}
