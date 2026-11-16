package com.example.auth.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.domain.usecase.auth.CheckLoginUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewmodel @Inject constructor(private val checkLoginUseCase: CheckLoginUseCase) : ViewModel()  {

    val _isLoggedIn= MutableStateFlow<Boolean?>(null)

    val isLoggedIn=_isLoggedIn.asStateFlow()

    init {
        isLoggedIn()
    }


    fun isLoggedIn(){
        viewModelScope.launch {
            _isLoggedIn.value = checkLoginUseCase()
        }
    }
    }

