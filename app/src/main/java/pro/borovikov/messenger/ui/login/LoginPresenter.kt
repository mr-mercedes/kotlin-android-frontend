package pro.borovikov.messenger.ui.login

interface LoginPresenter {
    fun executeLogin(username: String, password: String)
}