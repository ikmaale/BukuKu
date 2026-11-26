package com.ikmal.bukuku

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.ikmal.bukuku.ui.BukuKuApp
import com.ikmal.bukuku.ui.theme.BukuKuTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BukuKuTheme {
                BukuKuApp()
            }
        }
    }
}
