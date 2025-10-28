package com.example.riemon.ui.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class HomeViewModel : ViewModel() {

    private val _text = MutableLiveData<String>().apply {
        value = "Este es el fragmento de Inicio"
    }
    val text: LiveData<String> = _text

    fun setText(message: String) {
        _text.value = message
    }
}
