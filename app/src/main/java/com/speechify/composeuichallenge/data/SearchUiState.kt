package com.speechify.composeuichallenge.data

data class SearchUiState(
    val isLoading: Boolean = false, val books: List<Book> = emptyList(), val query: String = ""
)
