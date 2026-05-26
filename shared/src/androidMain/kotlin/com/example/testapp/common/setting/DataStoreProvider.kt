package com.crossplatform.settings

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import co.touchlab.kermit.Logger
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

class DataStoreProvider(
    private val dataStore: DataStore<Preferences>,
    private val encryptedDataCodec: EncryptedDataCodec,
) : DataStore<Preferences> {
    private val cachedPreferences = MutableStateFlow<Preferences?>(null)
    private val initMutex = Mutex()

    override val data: Flow<Preferences>
        get() =
            cachedPreferences.map { cached ->
                cached ?: initMutex.withLock {
                    cachedPreferences.value ?: loadAndDecryptPreferences().also {
                        cachedPreferences.value = it
                    }
                }
            }

    override suspend fun updateData(transform: suspend (t: Preferences) -> Preferences): Preferences {
        val currentPreferences =
            initMutex.withLock {
                cachedPreferences.value ?: loadAndDecryptPreferences()
            }
        val transformed = transform(currentPreferences)
        val encrypted =
            transformed
                .asMap()
                .mapValues { (key, value) ->
                    when (value) {
                        is String -> {
                            try {
                                encryptedDataCodec.encrypt(key.name, value)
                            } catch (exception: Exception) {
                                Logger.e(exception.message.orEmpty())
                                value
                            }
                        }
                        else -> value
                    }
                }.toPreferences()
        dataStore.updateData { encrypted }
        cachedPreferences.value = transformed

        return transformed
    }

    private suspend fun loadAndDecryptPreferences(): Preferences =
        dataStore.data
            .first()
            .asMap()
            .mapValues { (key, value) ->
                when (value) {
                    is String -> {
                        try {
                            encryptedDataCodec.decrypt(key.name, value.toByteArray())
                        } catch (exception: Exception) {
                            Logger.e(exception.message.orEmpty())
                            value
                        }
                    }
                    else -> value
                }
            }.toPreferences()
}
