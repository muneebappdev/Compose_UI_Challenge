package com.speechify.composeuichallenge

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.speechify.composeuichallenge.data.Book
import com.speechify.composeuichallenge.repository.BooksRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchScreenViewModel @Inject constructor(
    private val repository: BooksRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(SearchScreenUiState(isLoading = true))
    val uiState: StateFlow<SearchScreenUiState> = _uiState.asStateFlow()

    val search = MutableStateFlow("")

    init {
        loadBooks()
        search.debounce(300).filter { it.length >= 1 || it.isEmpty() }.onEach {
            if (it.isEmpty()) {
                _uiState.update { it.copy(books = uiState.value.allBooks) }
            } else {
                val filter = repository.searchBook(it)
                _uiState.update { it.copy(books = filter) }
            }
        }
    }

    private fun loadBooks() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            val books = repository.getBooks()
            _uiState.update { it.copy(allBooks = books, books = books, isLoading = false) }
        }
    }

    fun onQueryChange(query: String) {
        search.value = query
        _uiState.update { it.copy(query = query) }
    }
}

data class SearchScreenUiState(
    val isLoading: Boolean = false,
    val allBooks: List<Book> = emptyList(),
    val books: List<Book> = emptyList(),
    val error: String? = null,
    val query: String = ""
)