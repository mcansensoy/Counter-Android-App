package com.example.empty_app

import android.R
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

// ViewModel: Ekran döndürülse bile veriler (count, theme, language) korunur.
class CounterViewModel : ViewModel() {

    private val _count = MutableStateFlow(0) // Sayaç değeri
    val count: StateFlow<Int> = _count

    private val _isDarkTheme = MutableStateFlow(false) // Tema: false=Light, true=Dark
    val isDarkTheme: StateFlow<Boolean> = _isDarkTheme

    private val _isTurkish = MutableStateFlow(0) // Dil: 0=English, 1=Türkçe
    val isTurkish: StateFlow<Int> = _isTurkish

    fun increment() = _count.update { it + 1 } // Sayaç +1
    fun decrement() = _count.update { if (it > 0) it - 1 else 0 } // Sayaç -1 (0'dan küçük olmasın)
    fun reset() = _count.update { 0 } // Sayaç reset

    fun toggleTheme() = _isDarkTheme.update { !it } // Tema değiştir
    fun toggleLanguage() = _isTurkish.update { it.xor(1) } // Dil değiştir
}