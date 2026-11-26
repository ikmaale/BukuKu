package com.ikmal.bukuku.data

import kotlinx.coroutines.flow.Flow

/** Perantara antara ViewModel dan DAO, sehingga ViewModel tidak tahu detail Room. */
class BukuRepository(private val dao: BukuDao) {
    val semuaBuku: Flow<List<Buku>> = dao.semuaBuku()

    suspend fun ambil(id: Long): Buku? = dao.ambil(id)

    suspend fun simpan(buku: Buku) {
        if (buku.id == 0L) dao.tambah(buku) else dao.ubah(buku)
    }

    suspend fun hapus(buku: Buku) = dao.hapus(buku)
}
