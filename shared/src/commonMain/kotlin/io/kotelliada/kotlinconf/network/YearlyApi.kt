package io.kotelliada.kotlinconf.network

import co.touchlab.kermit.Logger
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.SingleIn
import io.kotelliada.kotlinconf.Conference
import io.kotelliada.kotlinconf.ConferenceInfo
import io.kotelliada.kotlinconf.di.ServerUrl
import io.kotelliada.kotlinconf.di.Year
import io.kotelliada.kotlinconf.di.YearlyScope
import io.kotelliada.kotlinconf.utils.Result
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.HttpRequestBuilder
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.bodyAsText
import io.ktor.http.HttpHeaders
import io.ktor.http.encodedPath
import io.ktor.http.takeFrom

@Inject
@SingleIn(YearlyScope::class)
class YearlyApi(
    private val httpClient: HttpClient,
    @ServerUrl private val baseUrl: String,
    private val globalLogger: Logger,
    @Year private val year: Int
) {
    private val logger = globalLogger.withTag("YearlyApi")

    suspend fun downloadConferenceData(userId: String): Result<Conference> {
        return httpClient.safeApiCall(
            logger = logger,
            request = { client -> client.get { apiUrl(userId, "conference") } },
            onSuccessBodyParser = { response -> response.body() }
        )
    }

    suspend fun downloadConferenceInfo(userId: String): Result<ConferenceInfo> {
        return httpClient.safeApiCall(
            logger = logger,
            request = { client -> client.get { apiUrl(userId, "conference-info") } },
            onSuccessBodyParser = { response -> response.body() }
        )
    }

    suspend fun acceptPrivacyNotice(userId: String): Result<Unit> {
        return httpClient.safeApiCall(
            logger = logger,
            request = { client ->
                client.post {
                    apiUrl(userId, "sign")
                    setBody(userId)
                }
            },
            onSuccessBodyParser = { }
        )
    }

    suspend fun downloadAsset(userId: String, path: String): Result<String> {
        return httpClient.safeApiCall(
            logger = logger,
            request = { client -> client.get { apiUrl(userId, path) } },
            onSuccessBodyParser = { response -> response.bodyAsText() }
        )
    }

    private fun HttpRequestBuilder.apiUrl(userId: String, path: String) {
        header(HttpHeaders.Authorization, "Bearer $userId")
        header(HttpHeaders.CacheControl, "no-cache")
        url {
            takeFrom(baseUrl)
            encodedPath = "$year/$path"
        }
    }
}
