package io.kotelliada.kotlinconf.network

import co.touchlab.kermit.Logger
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.SingleIn
import io.kotelliada.kotlinconf.AppConfig
import io.kotelliada.kotlinconf.di.ServerUrl
import io.kotelliada.kotlinconf.utils.Result
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.HttpRequestBuilder
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.http.HttpHeaders
import io.ktor.http.encodedPath
import io.ktor.http.takeFrom

@Inject
@SingleIn(AppScope::class)
class AppApi(
    private val httpClient: HttpClient,
    @ServerUrl private val baseUrl: String,
    private val globalLogger: Logger,
) {

    suspend fun fetchAppConfig(): Result<AppConfig> {
        return httpClient.safeApiCall(
            logger = globalLogger,
            request = { client -> client.get { apiUrl("config") } },
            onSuccessBodyParser = { response -> response.body() },
        )
    }

    private fun HttpRequestBuilder.apiUrl(path: String) {
        header(HttpHeaders.CacheControl, "no-cache")
        url {
            takeFrom(baseUrl)
            encodedPath = path
        }
    }
}
