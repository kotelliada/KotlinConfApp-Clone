package io.kotelliada.kotlinconf

import kotlinx.datetime.LocalDateTime
import kotlinx.serialization.Serializable
import kotlin.jvm.JvmInline

@Serializable
class Conference(
    val sessions: List<Session> = emptyList(),
    val speakers: List<Speaker> = emptyList()
)

@Serializable
class Session(
    val id: SessionId,
    val title: String,
    val description: String,
    val speakerIds: List<SpeakerId>,
    val location: String,
    val startsAt: LocalDateTime,
    val endsAt: LocalDateTime,
    val tags: List<String>? = null,
    val videoUrl: String? = null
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

@Serializable
@JvmInline
value class SessionId(val id: String)

@Serializable
@JvmInline
value class PartnerId(val id: String)

@Serializable
data class AppConfig(
    val currentYear: Int,
    val supportedYears: List<Int>,
)
