// data/remote/models/OdooRequest.kt
package com.example.testapp.auth.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * The base JSON-RPC request format required by Odoo.
 */
@Serializable
data class OdooRequest<T>(
    @SerialName("jsonrpc")
    val jsonrpc: String = "2.0",
    
    @SerialName("method")
    val method: String = "call",
    
    @SerialName("params")
    val params: T
)