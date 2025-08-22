package com.example.empty_app

import android.R
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class CounterViewModel : ViewModel() {

    private val _count = MutableStateFlow(0)
    val count: StateFlow<Int> = _count

    private val _isDarkTheme = MutableStateFlow(false)
    val isDarkTheme: StateFlow<Boolean> = _isDarkTheme

    private val _isTurkish = MutableStateFlow(0)
    val isTurkish: StateFlow<Int> = _isTurkish

    fun increment() = _count.update { it + 1 }
    fun decrement() = _count.update { if (it > 0) it - 1 else 0 }
    fun reset() = _count.update { 0 }

    fun toggleTheme() = _isDarkTheme.update { !it }
    fun toggleLanguage() = _isTurkish.update { it.xor(1) }
}