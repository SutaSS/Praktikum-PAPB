package com.example.paraktikumpapb.ui.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.paraktikumpapb.repository.QuoteRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class QuoteViewModel : ViewModel() {
    private val repository = QuoteRepository()
    private val _quote = MutableStateFlow("Tap the button to get a quote")
    val quote: StateFlow<String> get() = _quote
    fun fetchQuote() {
        viewModelScope.launch { _quote.value = "Loading..."
            val result = repository.getRandomQuote()
            _quote.value = result
        }
    }
}