package pro.borovikov.messenger.data.local

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit
import pro.borovikov.messenger.data.vo.UserVO

class AppPreferences private constructor() {
    private lateinit var preferences: SharedPreferences

    companion object {
        private val PREFERENCE_FILE_NAME = "APP_PREFERENCES"
        fun create(context: Context): AppPreferences {
            val appPreferences = AppPreferences()
            appPreferences.preferences = context
                .getSharedPreferences(PREFERENCE_FILE_NAME, 0)
            return appPreferences
        }
    }

    val accessToken: String?
        get() = preferences.getString("ACCESS_TOKEN", null)

    fun storeAccessToken(accessToken: String) {
        preferences.edit { putString("ACCESS_TOKEN", accessToken) }
    }

    val userDetails: UserVO
        get(): UserVO {
            return UserVO(
                preferences.getLong("ID", 0),
                preferences.getString("USERNAME", null),
                preferences.getString("PHONE_NUMBER", null),
                preferences.getString("STATUS", null),
                preferences.getString("CREATED_AT", null)
            )
        }

    fun storeUserDetails(user: UserVO) {
        preferences.edit {
            putLong("ID", user.id)
            putString("USERNAME", user.username).apply()
            putString("PHONE_NUMBER", user.phoneNumber).apply()
            putString("STATUS", user.status).apply()
            putString("CREATED_AT", user.createdAt).apply()
        }
    }

    fun clear() {
        preferences.edit {
            clear()
            apply()
        }
    }
}
