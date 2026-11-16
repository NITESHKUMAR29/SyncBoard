package com.example.data.local.repository

interface TokenEncryption {
    fun encrypt(value: String): String
    fun decrypt(value: String): String
}