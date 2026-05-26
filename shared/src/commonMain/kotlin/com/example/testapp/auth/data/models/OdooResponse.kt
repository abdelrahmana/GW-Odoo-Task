// data/remote/models/OdooResponse.kt
package com.example.testapp.auth.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * The base JSON-RPC response format returned by Odoo.
 */
@Serializable
data class OdooResponse<T>(
    @SerialName("jsonrpc")
    val jsonrpc: String,
    
    @SerialName("id")
    val id: Int?,
    
    @SerialName("result")
    val result: T?,
    
    @SerialName("error")
    val error: OdooError?
)
@Serializable
data class OdooError(
    @SerialName("code") val code: Int,
    @SerialName("message") val message: String,
    @SerialName("data") val data: OdooErrorData?
)
@Serializable
data class OdooErrorData(
    @SerialName("name") val name: String,
    @SerialName("debug") val debug: String,
    @SerialName("message") val message: String
)