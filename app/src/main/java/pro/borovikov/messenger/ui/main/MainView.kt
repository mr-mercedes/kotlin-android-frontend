package pro.borovikov.messenger.ui.main

import pro.borovikov.messenger.ui.BaseView

interface MainView : BaseView {

    fun showConversationsLoadError()

    fun showContactsLoadError()

    fun showConversationsScreen()

    fun showContactsScreen()

    fun getContactsFragment(): MainActivity.ContactsFragment

    fun getConversationsFragment(): MainActivity.ConversationsFragment

    fun showNoConversations()

    fun navigateToLogin()

    fun navigateToSettings()
}