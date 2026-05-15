package com.shaalevikas.app.di

import com.shaalevikas.app.data.repository.SupabaseAuthRepository
import com.shaalevikas.app.data.repository.SupabaseNeedRepository
import com.shaalevikas.app.data.repository.SupabasePledgeRepository
import com.shaalevikas.app.data.repository.SupabaseStorageRepository
import com.shaalevikas.app.domain.repository.AuthRepository
import com.shaalevikas.app.domain.repository.NeedRepository
import com.shaalevikas.app.domain.repository.PledgeRepository
import com.shaalevikas.app.domain.repository.StorageRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.ktor.client.HttpClient
import io.ktor.client.engine.android.Android
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.plugins.websocket.WebSockets
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    @Provides
    @Singleton
    @OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)
    fun provideJson(): Json = Json {
        ignoreUnknownKeys = true
        explicitNulls = false
        encodeDefaults = true
        prettyPrint = false
    }

    @Provides
    @Singleton
    fun provideHttpClient(json: Json): HttpClient = HttpClient(Android) {
        expectSuccess = false
        install(ContentNegotiation) { json(json) }
        install(WebSockets)
        install(Logging) { level = LogLevel.INFO }
    }
}

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    abstract fun bindAuthRepository(impl: SupabaseAuthRepository): AuthRepository

    @Binds
    abstract fun bindNeedRepository(impl: SupabaseNeedRepository): NeedRepository

    @Binds
    abstract fun bindPledgeRepository(impl: SupabasePledgeRepository): PledgeRepository

    @Binds
    abstract fun bindStorageRepository(impl: SupabaseStorageRepository): StorageRepository
}
