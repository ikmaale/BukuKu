package com.ikmal.bukuku.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.ikmal.bukuku.BukuUiState
import com.ikmal.bukuku.data.Buku

fun teksStatus(sudahDibaca: Boolean) = if (sudahDibaca) "Sudah dibaca" else "Belum dibaca"

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DaftarScreen(
    state: BukuUiState,
    onTambah: () -> Unit,
    onBuka: (Long) -> Unit,
    onModeRingkas: (Boolean) -> Unit
) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("BukuKu") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = onTambah) {
                Icon(Icons.Default.Add, contentDescription = "Tambah buku")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            // Pengaturan: Mode tampilan ringkas (disimpan di DataStore)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Mode tampilan ringkas", style = MaterialTheme.typography.bodyLarge)
                Switch(checked = state.modeRingkas, onCheckedChange = onModeRingkas)
            }

            when {
                state.memuat -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }

                state.daftar.isEmpty() -> Box(
                    Modifier
                        .fillMaxSize()
                        .padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "Belum ada buku. Tekan tombol + untuk menambah buku pertama Anda.",
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.bodyLarge
                    )
                }

                else -> LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp)
                ) {
                    items(state.daftar, key = { it.id }) { buku ->
                        BukuItem(buku, state.modeRingkas) { onBuka(buku.id) }
                    }
                }
            }
        }
    }
}

@Composable
private fun BukuItem(buku: Buku, ringkas: Boolean, onKlik: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onKlik)
    ) {
        if (ringkas) {
            // Tampilan ringkas: satu baris (judul + status)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    buku.judul,
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.weight(1f)
                )
                Text(teksStatus(buku.sudahDibaca), style = MaterialTheme.typography.labelMedium)
            }
        } else {
            Column(Modifier.padding(16.dp)) {
                Text(buku.judul, style = MaterialTheme.typography.titleMedium)
                Text(
                    "${buku.penulis.ifBlank { "-" }} · ${buku.kategori.ifBlank { "-" }}",
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    teksStatus(buku.sudahDibaca),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}
