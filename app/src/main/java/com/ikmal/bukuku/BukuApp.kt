package com.ikmal.bukuku

import android.app.Application
import com.ikmal.bukuku.data.BukuDatabase
import com.ikmal.bukuku.data.BukuRepository
import com.ikmal.bukuku.data.SettingsRepository

/** Class Application: tempat membuat repository satu kali untuk seluruh aplikasi. */
class BukuApp : Application() {
    val bukuRepository: BukuRepository by lazy {
        BukuRepository(BukuDatabase.dapatkan(this).bukuDao())
    }
    val settingsRepository: SettingsRepository by lazy {
        SettingsRepository(this)
    }
}
