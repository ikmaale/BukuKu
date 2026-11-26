package com.ikmal.bukuku.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

@Composable
fun BukuKuTheme(content: @Composable () -> Unit) {
    val gelap = isSystemInDarkTheme()
    val context = LocalContext.current
    val skemaWarna = when {
        Build.VERSION.SDK_INT >= Build.VERSION_CODES.S ->
            if (gelap) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        gelap -> darkColorScheme()
        else -> lightColorScheme()
    }
    MaterialTheme(colorScheme = skemaWarna, content = content)
}
