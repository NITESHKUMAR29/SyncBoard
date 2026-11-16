package com.example.data.di

import com.example.data.local.repository.TokenEncryption
import com.example.data.local.repository.TokenEncryptionImpl
import com.example.data.repository.AuthRepositoryImpl
import com.example.data.local.repository.TokenRepositoryImpl
import com.example.domain.repository.AuthRepository
import com.example.domain.repository.TokenRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindAuthRepository(
        authRepositoryImpl: AuthRepositoryImpl
    ): AuthRepository

    @Binds
    @Singleton
    abstract  fun bindTokenRepository(tokenRepositoryImpl: TokenRepositoryImpl): TokenRepository

    @Binds
    @Singleton
    abstract fun bindTokenEncryption(
        impl: TokenEncryptionImpl
    ): TokenEncryption

}