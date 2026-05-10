package pro.borovikov.messenger.data.remote.repository

import android.content.Context
import android.database.Observable
import pro.borovikov.messenger.data.local.AppPreferences
import pro.borovikov.messenger.data.vo.ConversationListVO
import pro.borovikov.messenger.data.vo.ConversationVO
import pro.borovikov.messenger.service.MessengerApiService

class ConversationRepositoryImpl(ctx: Context) : ConversationRepository {

    private val preferences: AppPreferences = AppPreferences.create(ctx)
    private val service: MessengerApiService = MessengerApiService.getInstance()

    override fun findConversationById(id: Long): Observable<ConversationVO> {
        return service.showConversation(id, preferences.accessToken as String)
    }

    override fun all(): Observable<ConversationListVO> {
        return service.listConversations(preferences.accessToken as String)
    }
}