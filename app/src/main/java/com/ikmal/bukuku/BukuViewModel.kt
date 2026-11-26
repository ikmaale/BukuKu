package com.ikmal.bukuku

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.ikmal.bukuku.data.Buku
import com.ikmal.bukuku.data.BukuRepository
import com.ikmal.bukuku.data.SettingsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/** State layar Daftar dan Detail. */
data class BukuUiState(
    val daftar: List<Buku> = emptyList(),
    val modeRingkas: Boolean = false,
    val memuat: Boolean = true
)

/** State layar Form Tambah/Ubah. */
data class FormUiState(
    val id: Long = 0,
    val judul: String = "",
    val penulis: String = "",
    val kategori: String = "",
    val sudahDibaca: Boolean = false,
    val pesanJudul: String? = null
)

class BukuViewModel(
    private val repository: BukuRepository,
    private val settings: SettingsRepository
) : ViewModel() {

    /** Gabungan data Room dan preferensi DataStore menjadi satu state. */
    val uiState: StateFlow<BukuUiState> =
        combine(repository.semuaBuku, settings.modeRingkas) { daftar, ringkas ->
            BukuUiState(daftar = daftar, modeRingkas = ringkas, memuat = false)
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = BukuUiState()
        )

    private val _form = MutableStateFlow(FormUiState())
    val form: StateFlow<FormUiState> = _form.asStateFlow()

    // ---------- Event dari UI ----------

    fun setModeRingkas(aktif: Boolean) {
        viewModelScope.launch { settings.setModeRingkas(aktif) }
    }

    /** Dipanggil saat layar Form dibuka. id = -1 berarti tambah baru. */
    fun muatForm(id: Long) {
        if (id == -1L) {
            _form.value = FormUiState()
        } else {
            viewModelScope.launch {
                repository.ambil(id)?.let { b ->
                    _form.value = FormUiState(
                        id = b.id,
                        judul = b.judul,
                        penulis = b.penulis,
                        kategori = b.kategori,
                        sudahDibaca = b.sudahDibaca
                    )
                }
            }
        }
    }

    fun ubahJudul(nilai: String) =
        _form.update { it.copy(judul = nilai, pesanJudul = null) }

    fun ubahPenulis(nilai: String) = _form.update { it.copy(penulis = nilai) }

    fun ubahKategori(nilai: String) = _form.update { it.copy(kategori = nilai) }

    /** Validasi: judul tidak boleh kosong. Jika valid, simpan lalu panggil onSelesai. */
    fun simpan(onSelesai: () -> Unit) {
        val f = _form.value
        if (f.judul.isBlank()) {
            _form.update { it.copy(pesanJudul = "Judul tidak boleh kosong") }
            return
        }
        viewModelScope.launch {
            repository.simpan(
                Buku(
                    id = f.id,
                    judul = f.judul.trim(),
                    penulis = f.penulis.trim(),
                    kategori = f.kategori.trim(),
                    sudahDibaca = f.sudahDibaca
                )
            )
            onSelesai()
        }
    }

    fun ubahStatus(buku: Buku) {
        viewModelScope.launch {
            repository.simpan(buku.copy(sudahDibaca = !buku.sudahDibaca))
        }
    }

    fun hapus(buku: Buku) {
        viewModelScope.launch { repository.hapus(buku) }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as BukuApp
                BukuViewModel(app.bukuRepository, app.settingsRepository)
            }
        }
    }
}
