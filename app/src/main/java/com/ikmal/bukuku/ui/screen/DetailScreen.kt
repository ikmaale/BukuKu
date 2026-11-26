package com.ikmal.bukuku.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ikmal.bukuku.data.Buku

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    buku: Buku?,
    onKembali: () -> Unit,
    onUbah: (Long) -> Unit,
    onUbahStatus: (Buku) -> Unit,
    onHapus: (Buku) -> Unit
) {
    var tampilkanKonfirmasi by rememberSaveable { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detail Buku") },
                navigationIcon = {
                    IconButton(onClick = onKembali) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali")
                    }
                }
            )
        }
    ) { padding ->
        if (buku == null) {
            Box(Modifier.fillMaxSize().padding(padding))
            return@Scaffold
        }

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(buku.judul, style = MaterialTheme.typography.headlineSmall)
            BarisInfo("Penulis", buku.penulis.ifBlank { "-" })
            BarisInfo("Kategori", buku.kategori.ifBlank { "-" })
            BarisInfo("Status", teksStatus(buku.sudahDibaca))

            Button(onClick = { onUbahStatus(buku) }, modifier = Modifier.fillMaxWidth()) {
                Text(if (buku.sudahDibaca) "Tandai belum dibaca" else "Tandai sudah dibaca")
            }
            OutlinedButton(onClick = { onUbah(buku.id) }, modifier = Modifier.fillMaxWidth()) {
                Text("Ubah data")
            }
            OutlinedButton(
                onClick = { tampilkanKonfirmasi = true },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Hapus buku", color = MaterialTheme.colorScheme.error)
            }
        }

        if (tampilkanKonfirmasi) {
            AlertDialog(
                onDismissRequest = { tampilkanKonfirmasi = false },
                title = { Text("Hapus buku?") },
                text = { Text("\"${buku.judul}\" akan dihapus dari daftar.") },
                confirmButton = {
                    TextButton(onClick = {
                        tampilkanKonfirmasi = false
                        onHapus(buku)
                    }) { Text("Hapus") }
                },
                dismissButton = {
                    TextButton(onClick = { tampilkanKonfirmasi = false }) { Text("Batal") }
                }
            )
        }
    }
}

@Composable
private fun BarisInfo(label: String, nilai: String) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("$label:", style = MaterialTheme.typography.labelLarge)
        Text(nilai, style = MaterialTheme.typography.bodyLarge)
    }
}
