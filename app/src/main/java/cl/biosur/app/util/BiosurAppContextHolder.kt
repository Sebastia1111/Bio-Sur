package cl.biosur.app.util

import android.app.Application


object BiosurAppContextHolder {
    @Volatile
    var appContext: android.content.Context? = null
        private set

    fun init(app: Application) {
        appContext = app.applicationContext
    }
}
