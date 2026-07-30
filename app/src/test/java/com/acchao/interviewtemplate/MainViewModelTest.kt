package com.acchao.interviewtemplate

import com.acchao.interviewtemplate.data.Item
import com.acchao.interviewtemplate.data.MainRepository
import com.acchao.interviewtemplate.ui.main.MainUiState
import com.acchao.interviewtemplate.ui.main.MainViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class MainViewModelTest {

    private val dispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(dispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `emits success with items from the repository`() = runTest(dispatcher) {
        val expected = listOf(Item(1, "a", "b"), Item(2, "c", "d"))
        val viewModel = MainViewModel(FakeMainRepository(expected))

        advanceUntilIdle()

        val state = viewModel.uiState.value
        assertTrue("expected Success but was $state", state is MainUiState.Success)
        assertEquals(expected, (state as MainUiState.Success).items)
    }

    @Test
    fun `emits error when the repository throws`() = runTest(dispatcher) {
        val viewModel = MainViewModel(FakeMainRepository(error = "boom"))

        advanceUntilIdle()

        val state = viewModel.uiState.value
        assertTrue("expected Error but was $state", state is MainUiState.Error)
        assertEquals("boom", (state as MainUiState.Error).message)
    }

    private class FakeMainRepository(
        private val items: List<Item> = emptyList(),
        private val error: String? = null
    ) : MainRepository {
        override suspend fun getItems(): List<Item> {
            error?.let { throw IllegalStateException(it) }
            return items
        }
    }
}
