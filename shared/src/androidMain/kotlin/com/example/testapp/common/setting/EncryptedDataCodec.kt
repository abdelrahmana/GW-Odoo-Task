package com.crossplatform.settings

import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties.BLOCK_MODE_GCM
import android.security.keystore.KeyProperties.ENCRYPTION_PADDING_NONE
import android.security.keystore.KeyProperties.KEY_ALGORITHM_AES
import android.security.keystore.KeyProperties.PURPOSE_DECRYPT
import android.security.keystore.KeyProperties.PURPOSE_ENCRYPT
import android.util.Base64
import java.security.KeyStore
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec

class EncryptedDataCodec {
    private val keyStoreProvider = "AndroidKeyStore"
    private val cipher = Cipher.getInstance("AES/GCM/NoPadding")
    private val charset by lazy {
        charset("UTF-8")
    }
    private val keyStore by lazy {
        KeyStore.getInstance(keyStoreProvider).apply {
            load(null)
        }
    }
    private val keyGenerator by lazy {
        KeyGenerator.getInstance(KEY_ALGORITHM_AES, keyStoreProvider)
    }
    private val gCMParameterLength = 128

    fun encrypt(
        key: String,
        value: String,
    ): String {
        cipher.init(Cipher.ENCRYPT_MODE, generateSecretKey(key))
        val encrypted = cipher.doFinal(value.toByteArray())
        val iv = cipher.iv
        val combined = iv + encrypted
        return Base64.encodeToString(combined, Base64.NO_WRAP)
    }

    fun decrypt(
        key: String,
        value: ByteArray,
    ): String {
        val combined = Base64.decode(value, Base64.NO_WRAP)
        val iv = combined.copyOfRange(0, 12)
        val encryptedData = combined.copyOfRange(12, combined.size)
        cipher.init(Cipher.DECRYPT_MODE, getSecretKey(key), GCMParameterSpec(gCMParameterLength, iv))
        return cipher.doFinal(encryptedData).toString(charset)
    }

    private fun generateSecretKey(keyAlias: String): SecretKey? {
        if (keyStore.containsAlias(keyAlias)) {
            return getSecretKey(keyAlias)
        }

        return keyGenerator
            .apply {
                init(
                    KeyGenParameterSpec
                        .Builder(keyAlias, PURPOSE_ENCRYPT or PURPOSE_DECRYPT)
                        .setBlockModes(BLOCK_MODE_GCM)
                        .setEncryptionPaddings(ENCRYPTION_PADDING_NONE)
                        .build(),
                )
            }.generateKey()
    }

    private fun getSecretKey(keyAlias: String) = (keyStore.getEntry(keyAlias, null) as? KeyStore.SecretKeyEntry)?.secretKey
}
