package io.kotelliada.kotlinconf

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonIgnoreUnknownKeys
import kotlin.jvm.JvmInline

@Serializable
@JsonIgnoreUnknownKeys
class Conference(
    val speakers: List<Speaker> = emptyList()
)

@Serializable
class Speaker(
    val id: SpeakerId,
    val name: String,
    val position: String,
    val description: String,
    val photoUrl: String
)

@Serializable
@JvmInline
value class SpeakerId(val id: String)
