package com.cricket.crickherostask.presentation.comments

import com.cricket.crickherostask.domain.model.CommentResponse
import com.cricket.crickherostask.domain.usecase.comment.GetCommentsUseCase
import com.cricket.crickherostask.presentation.features.comments.CommentsIntent
import com.cricket.crickherostask.presentation.features.comments.CommentsViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.*
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.any
import org.mockito.kotlin.whenever

@ExperimentalCoroutinesApi
class CommentsViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var getCommentsUseCase: GetCommentsUseCase
    private lateinit var viewModel: CommentsViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        getCommentsUseCase = mock()
        // Provide a default stub for all tests since ViewModel calls it in init
        whenever(getCommentsUseCase(any())).thenReturn(flowOf(Result.success(
            CommentResponse(emptyList(), null, 1, false)
        )))
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `loadInitial should update state with comments`() = runTest {
        val dummyResponse = CommentResponse(
            comments = emptyList(),
            nextPage = null,
            currentPage = 1,
            hasNext = false
        )
        whenever(getCommentsUseCase(1)).thenReturn(flowOf(Result.success(dummyResponse)))

        viewModel = CommentsViewModel(getCommentsUseCase)
        advanceUntilIdle()

        val state = viewModel.state.value
        assertFalse(state.isLoading)
        assertEquals(1, state.currentPage)
        assertFalse(state.hasNext)
    }

    @Test
    fun `onTextChanged should update character count`() = runTest {
        viewModel = CommentsViewModel(getCommentsUseCase)
        viewModel.handleIntent(CommentsIntent.OnTextChanged("Hello World"))

        assertEquals("Hello World", viewModel.state.value.inputText)
        assertEquals(11, viewModel.state.value.characterCount)
    }
}
