package com.ikmal.bukuku.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ikmal.bukuku.FormUiState

private val saranKategori = listOf("Novel", "Teknologi", "Biografi")

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormScreen(
    form: FormUiState,
    onJudul: (String) -> Unit,
    onPenulis: (String) -> Unit,
    onKategori: (String) -> Unit,
    onSimpan: () -> Unit,
    onKembali: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (form.id == 0L) "Tambah Buku" else "Ubah Buku") },
                navigationIcon = {
                    IconButton(onClick = onKembali) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = form.judul,
                onValueChange = onJudul,
                label = { Text("Judul *") },
                isError = form.pesanJudul != null,
                supportingText = { form.pesanJudul?.let { Text(it) } },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = form.penulis,
                onValueChange = onPenulis,
                label = { Text("Penulis") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = form.kategori,
                onValueChange = onKategori,
                label = { Text("Kategori") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                saranKategori.forEach { kategori ->
                    AssistChip(onClick = { onKategori(kategori) }, label = { Text(kategori) })
                }
            }
            Button(onClick = onSimpan, modifier = Modifier.fillMaxWidth()) {
                Text("Simpan")
            }
        }
    }
}
