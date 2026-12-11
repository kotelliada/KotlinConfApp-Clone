package io.kotelliada.kotlinconf

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.SingleIn
import io.kotelliada.kotlinconf.network.AppApi
import io.kotelliada.kotlinconf.storage.ApplicationStorage
import io.kotelliada.kotlinconf.utils.Result
import kotlinx.coroutines.flow.first

@SingleIn(AppScope::class)
@Inject
class ConferenceService(
    private val applicationStorage: ApplicationStorage,
    private val appApi: AppApi
) {

    suspend fun fetchAppConfig(): Result<AppConfig> {
        return appApi.fetchAppConfig()
    }

    suspend fun isOnboardingComplete(): Boolean {
        return applicationStorage.isOnboardingComplete().first()
    }

    suspend fun completeOnboarding() {
        applicationStorage.setOnboardingComplete(true)
    }
}
