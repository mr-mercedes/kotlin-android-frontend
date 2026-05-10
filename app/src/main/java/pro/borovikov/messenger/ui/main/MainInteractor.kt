package pro.borovikov.messenger.ui.main

import pro.borovikov.messenger.data.vo.ConversationListVO
import pro.borovikov.messenger.data.vo.UserListVO

interface MainInteractor {

    interface OnConversationsLoadFinishedListener {
        fun onConversationsLoadSuccess(conversationsListVo: ConversationListVO)
        fun onConversationsLoadError()
    }

    interface OnContactsLoadFinishedListener {
        fun onContactsLoadSuccess(userListVO: UserListVO)
        fun onContactsLoadError()
    }

    interface OnLogoutFinishedListener {
        fun onLogoutSuccess()
    }

    fun loadContacts(listener: OnContactsLoadFinishedListener)

    fun loadConversations(listener: OnConversationsLoadFinishedListener)
    fun logout(listener: OnLogoutFinishedListener)
}