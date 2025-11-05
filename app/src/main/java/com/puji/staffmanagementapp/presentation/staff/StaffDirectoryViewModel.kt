package com.puji.staffmanagementapp.presentation.staff

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.puji.staffmanagementapp.core.util.ResultState
import com.puji.staffmanagementapp.domain.model.StaffPage
import com.puji.staffmanagementapp.domain.usecase.GetStaffPageUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * Handles staff directory pagination and state management.
 */
@HiltViewModel
class StaffDirectoryViewModel @Inject constructor(
    private val getStaffPageUseCase: GetStaffPageUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _uiState = MutableStateFlow(StaffDirectoryUiState())
    val uiState: StateFlow<StaffDirectoryUiState> = _uiState.asStateFlow()

    private val token: String = checkNotNull(
        savedStateHandle["token"]
    ) { "Token is required to open staff directory." }

    init {
        _uiState.value = _uiState.value.copy(token = token)
        loadInitial()
    }

    fun loadInitial() {
        if (_uiState.value.staff.isNotEmpty()) return
        fetchStaff(page = 1, isInitialLoad = true)
    }

    fun loadMore() {
        val state = _uiState.value
        val nextPage = state.nextPage ?: return
        if (state.isInitialLoading || state.isAppending || state.isEndReached) return
        fetchStaff(page = nextPage, isInitialLoad = false)
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(errorMessage = null)
    }

    private fun fetchStaff(page: Int, isInitialLoad: Boolean) {
        viewModelScope.launch {
            getStaffPageUseCase(page).collect { result ->
                when (result) {
                    ResultState.Loading -> setLoadingState(isInitialLoad)
                    is ResultState.Success -> updateWithResult(result.data, isInitialLoad)
                    is ResultState.Error -> setErrorState(result.message)
                }
            }
        }
    }

    private fun setLoadingState(isInitialLoad: Boolean) {
        _uiState.value = _uiState.value.copy(
            isInitialLoading = isInitialLoad,
            isAppending = !isInitialLoad,
            errorMessage = null
        )
    }

    private fun updateWithResult(
        staffPage: StaffPage,
        isInitialLoad: Boolean
    ) {
        val currentState = _uiState.value
        val updatedList = if (isInitialLoad) {
            staffPage.members
        } else {
            currentState.staff + staffPage.members
        }
        val isLastPage = staffPage.isLastPage
        val nextPage = if (isLastPage) null else staffPage.page + 1

        _uiState.value = currentState.copy(
            staff = updatedList,
            isInitialLoading = false,
            isAppending = false,
            errorMessage = null,
            nextPage = nextPage,
            isEndReached = isLastPage
        )
    }

    private fun setErrorState(message: String) {
        _uiState.value = _uiState.value.copy(
            isInitialLoading = false,
            isAppending = false,
            errorMessage = message.ifBlank { "Unable to load staff members." }
        )
    }
}
