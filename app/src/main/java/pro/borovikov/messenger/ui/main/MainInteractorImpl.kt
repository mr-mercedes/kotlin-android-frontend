package pro.borovikov.messenger.ui.main

import android.content.Context
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import pro.borovikov.messenger.data.local.AppPreferences
import pro.borovikov.messenger.data.remote.repository.ConversationRepository
import pro.borovikov.messenger.data.remote.repository.ConversationRepositoryImpl
import pro.borovikov.messenger.data.remote.repository.UserRepository
import pro.borovikov.messenger.data.remote.repository.UserRepositoryImpl
import pro.borovikov.messenger.data.vo.ConversationListVO
import pro.borovikov.messenger.data.vo.UserListVO

class MainInteractorImpl(val context: Context) : MainInteractor {

    private val userRepository: UserRepository = UserRepositoryImpl(context)
    private val conversationRepository: ConversationRepository =
        ConversationRepositoryImpl(context)

    override fun loadContacts(listener: MainInteractor.OnContactsLoadFinishedListener) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val res = userRepository.all()
                withContext(Dispatchers.Main) {
                    if (res.isSuccessful) {
                        listener.onContactsLoadSuccess(res.body() as UserListVO)
                    }
                }
            } catch (e: Exception) {
                listener.onContactsLoadError()
                e.printStackTrace()
            }
        }

    }

    override fun loadConversations(listener: MainInteractor.OnConversationsLoadFinishedListener) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val res = conversationRepository.all()
                withContext(Dispatchers.Main) {
                    if (res.isSuccessful) {
                        listener.onConversationsLoadSuccess(res.body() as ConversationListVO)
                    }
                }
            } catch (e: Exception) {
                listener.onConversationsLoadError()
                e.printStackTrace()
            }
        }
    }

    override fun logout(listener: MainInteractor.OnLogoutFinishedListener) {
        val preferences: AppPreferences = AppPreferences.create(context)
        preferences.clear()
        listener.onLogoutSuccess()
    }
}