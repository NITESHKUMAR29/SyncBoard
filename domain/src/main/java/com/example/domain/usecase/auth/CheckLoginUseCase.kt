package com.example.domain.usecase.auth


import com.example.domain.repository.TokenRepository
import javax.inject.Inject

class CheckLoginUseCase @Inject constructor(private val authRepository: TokenRepository)  {
    suspend operator fun invoke(): Boolean {
        return authRepository.isLoggedIn()
    }
}