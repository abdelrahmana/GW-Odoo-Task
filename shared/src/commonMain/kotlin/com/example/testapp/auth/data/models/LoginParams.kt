package com.example.testapp.auth.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
@Serializable
data class LoginParams(
    @SerialName("db") val db: String,
    @SerialName("login") val login: String,
    @SerialName("password") val password: String
)