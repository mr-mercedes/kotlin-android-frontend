package pro.borovikov.messenger.data.remote.repository

import pro.borovikov.messenger.data.vo.ConversationListVO
import pro.borovikov.messenger.data.vo.ConversationVO
import retrofit2.Response

interface ConversationRepository {

    fun findConversationById(id: Long): Response<ConversationVO>
    fun all(): Response<ConversationListVO>
}