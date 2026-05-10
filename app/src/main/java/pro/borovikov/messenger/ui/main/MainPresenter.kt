package pro.borovikov.messenger.ui.main

interface MainPresenter {
    fun loadConversations()
    fun loadContacts()
    fun executeLogout()
}