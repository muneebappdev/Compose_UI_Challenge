package com.speechify.composeuichallenge

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.util.copy
import com.speechify.composeuichallenge.data.Book
import com.speechify.composeuichallenge.repository.BooksRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailsViewModel @Inject constructor(
    private val repository: BooksRepository,
    private val savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val id : String? = savedStateHandle["id"]

    private val _uiState = MutableStateFlow(DetailsUiState(isLoading = true))


    init {

    }

    private fun loadBookDetails(id : String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            val book = repository.getBook(id)
            _uiState.update { it.copy(book = book, isLoading = false) }
        }
    }
}

data class DetailsUiState (
    val isLoading : Boolean = false,
    val book : Book? = null,
    val error : String? = null
)