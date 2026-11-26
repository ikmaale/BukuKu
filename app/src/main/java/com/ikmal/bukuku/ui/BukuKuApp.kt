package com.ikmal.bukuku.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.ikmal.bukuku.BukuViewModel
import com.ikmal.bukuku.ui.screen.DaftarScreen
import com.ikmal.bukuku.ui.screen.DetailScreen
import com.ikmal.bukuku.ui.screen.FormScreen

object Rute {
    const val DAFTAR = "daftar"
    const val DETAIL = "detail/{id}"
    const val FORM = "form/{id}"

    fun detail(id: Long) = "detail/$id"
    fun form(id: Long) = "form/$id"   // id = -1 berarti tambah baru
}

@Composable
fun BukuKuApp(vm: BukuViewModel = viewModel(factory = BukuViewModel.Factory)) {
    val nav = rememberNavController()
    val state by vm.uiState.collectAsStateWithLifecycle()
    val form by vm.form.collectAsStateWithLifecycle()
    val argumenId = listOf(navArgument("id") { type = NavType.LongType })

    NavHost(navController = nav, startDestination = Rute.DAFTAR) {

        composable(Rute.DAFTAR) {
            DaftarScreen(
                state = state,
                onTambah = { nav.navigate(Rute.form(-1L)) },
                onBuka = { id -> nav.navigate(Rute.detail(id)) },
                onModeRingkas = vm::setModeRingkas
            )
        }

        composable(Rute.DETAIL, arguments = argumenId) { entry ->
            val id = entry.arguments?.getLong("id") ?: -1L
            DetailScreen(
                buku = state.daftar.find { it.id == id },
                onKembali = { nav.popBackStack() },
                onUbah = { nav.navigate(Rute.form(it)) },
                onUbahStatus = vm::ubahStatus,
                onHapus = { buku ->
                    vm.hapus(buku)
                    nav.popBackStack()
                }
            )
        }

        composable(Rute.FORM, arguments = argumenId) { entry ->
            val id = entry.arguments?.getLong("id") ?: -1L
            LaunchedEffect(id) { vm.muatForm(id) }
            FormScreen(
                form = form,
                onJudul = vm::ubahJudul,
                onPenulis = vm::ubahPenulis,
                onKategori = vm::ubahKategori,
                onSimpan = { vm.simpan { nav.popBackStack() } },
                onKembali = { nav.popBackStack() }
            )
        }
    }
}
