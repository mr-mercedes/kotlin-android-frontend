package pro.borovikov.messenger.ui

import android.content.Context

interface BaseView {
    fun bindViews()
    fun getContext(): Context
}