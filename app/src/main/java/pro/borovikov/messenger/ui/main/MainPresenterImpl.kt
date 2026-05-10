package pro.borovikov.messenger.ui.main

import pro.borovikov.messenger.data.vo.ConversationListVO
import pro.borovikov.messenger.data.vo.UserListVO

class MainPresenterImpl(val view: MainView) : MainPresenter,
    MainInteractor.OnConversationsLoadFinishedListener,
    MainInteractor.OnContactsLoadFinishedListener,
    MainInteractor.OnLogoutFinishedListener {

    private val interactor: MainInteractor = MainInteractorImpl(view.getContext())

    override fun loadConversations() {
        interactor.loadConversations(this)
    }

    override fun loadContacts() {
        interactor.loadContacts(this)
    }

    override fun executeLogout() {
        interactor.logout(this)
    }

    override fun onConversationsLoadSuccess(conversationsListVo: ConversationListVO) {
        if (!conversationsListVo.conversations.isEmpty()) {
            val conversationsFragment = view.getConversationsFragment()
            val conversations = conversationsFragment.conversations
            val adapter = conversationsFragment.conversationsAdapter
            conversations.clear()
            adapter.notifyDataSetChanged()
            conversationsListVo.conversations.forEach { contact ->
                conversations.add(contact)
                adapter.notifyItemInserted(conversations.size - 1)
            }
        } else {
            view.showNoConversations()
        }
    }

    override fun onConversationsLoadError() {
        TODO("Not yet implemented")
    }

    override fun onContactsLoadSuccess(userListVO: UserListVO) {
        val contactsFragment = view.getContactFragment()
        val contacts = contactsFragment.contacts
        val adapter = contactsFragment.contactFragment.contactAdapter
        contacts.clear()
        adapter.notifyDataSetChanged()
        userListVO.users.forEach { contact ->
            contacts.add(contact)
            contactsFragment.contactsAdapter.notifyItemInserted(contacts.size - 1)
        }
    }

    override fun onContactsLoadError() {
        view.showContactLoadError()
    }

    override fun onLogoutSuccess() {
        view.navigateToLogin()
    }
}