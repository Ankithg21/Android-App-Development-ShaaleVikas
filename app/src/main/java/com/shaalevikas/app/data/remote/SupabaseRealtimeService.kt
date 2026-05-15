package com.shaalevikas.app.data.remote

import com.shaalevikas.app.data.local.SessionManager
import io.ktor.client.HttpClient
import io.ktor.client.plugins.websocket.webSocket
import io.ktor.websocket.Frame
import io.ktor.websocket.readText
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.conflate
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.buildJsonArray
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SupabaseRealtimeService @Inject constructor(
    private val manager: SupabaseManager,
    private val sessionManager: SessionManager,
    private val json: Json
) {
    fun tableEvents(tableName: String): Flow<Unit> = callbackFlow {
        val job = launch(Dispatchers.IO) {
            while (isActive) {
                try {
                    val token = sessionManager.currentSession()?.accessToken
                    manager.httpClient.webSocket(urlString = manager.realtimeUrl) {
                        val topic = "realtime:public:$tableName"
                        val join = buildJsonObject {
                            put("topic", topic)
                            put("event", "phx_join")
                            put("ref", "1")
                            put(
                                "payload",
                                buildJsonObject {
                                    put(
                                        "config",
                                        buildJsonObject {
                                            put(
                                                "postgres_changes",
                                                buildJsonArray {
                                                    add(
                                                        buildJsonObject {
                                                            put("event", "*")
                                                            put("schema", "public")
                                                            put("table", tableName)
                                                        }
                                                    )
                                                }
                                            )
                                            put("broadcast", buildJsonObject { put("self", false) })
                                            put("presence", buildJsonObject { put("key", "") })
                                        }
                                    )
                                    if (!token.isNullOrBlank()) put("access_token", token)
                                }
                            )
                        }
                        send(Frame.Text(json.encodeToString(join)))
                        trySend(Unit)

                        val heartbeat = launch {
                            var ref = 2
                            while (isActive) {
                                delay(25_000)
                                val payload = buildJsonObject {
                                    put("topic", "phoenix")
                                    put("event", "heartbeat")
                                    put("payload", buildJsonObject { })
                                    put("ref", (ref++).toString())
                                }
                                send(Frame.Text(json.encodeToString(payload)))
                            }
                        }

                        for (frame in incoming) {
                            if (frame is Frame.Text) {
                                val text = frame.readText()
                                if (
                                    text.contains("postgres_changes", ignoreCase = true) ||
                                    text.contains("\"event\":\"UPDATE\"", ignoreCase = true) ||
                                    text.contains("\"event\":\"INSERT\"", ignoreCase = true) ||
                                    text.contains("\"event\":\"DELETE\"", ignoreCase = true)
                                ) {
                                    trySend(Unit)
                                }
                            }
                        }
                        heartbeat.cancel()
                    }
                } catch (_: Exception) {
                    delay(3_000)
                }
            }
        }
        awaitClose { job.cancel() }
    }.conflate()
}
