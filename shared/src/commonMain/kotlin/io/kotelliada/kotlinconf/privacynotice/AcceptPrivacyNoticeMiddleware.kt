package io.kotelliada.kotlinconf.privacynotice

import io.kotelliada.kotlinconf.ConferenceService
import io.kotelliada.kotlinconf.utils.Result
import io.kotelliada.mvi.Middleware
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.filterIsInstance
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow

@OptIn(ExperimentalCoroutinesApi::class)
class AcceptPrivacyNoticeMiddleware(
    private val conferenceService: ConferenceService
): Middleware<PrivacyNoticeComponent.Action, UiState, PrivacyNoticeComponent.Effect> {

    override fun bind(
        actions: Flow<PrivacyNoticeComponent.Action>,
        state: StateFlow<UiState>,
        emitEffect: (PrivacyNoticeComponent.Effect) -> Unit
    ): Flow<PrivacyNoticeComponent.Action> {
        return actions
            .filterIsInstance<PrivacyNoticeComponent.UiAction.AcceptPrivacyNotice>()
            .flatMapLatest {
                flow {
                    emit(PrivacyNoticeComponent.InternalAction.AcceptingPrivacyStarted())

                    val result = conferenceService.acceptPrivacyNotice()

                    if (result is Result.Success) {
                        emitEffect(PrivacyNoticeComponent.Effect.PrivacyAccepted())
                    } else {
                        emit(PrivacyNoticeComponent.InternalAction.AcceptingPrivacyFailed())
                    }
                }
            }
    }
}
