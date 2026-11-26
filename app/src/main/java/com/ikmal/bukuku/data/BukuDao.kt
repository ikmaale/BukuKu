package com.ikmal.bukuku.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface BukuDao {
    @Query("SELECT * FROM buku ORDER BY id DESC")
    fun semuaBuku(): Flow<List<Buku>>

    @Query("SELECT * FROM buku WHERE id = :id")
    suspend fun ambil(id: Long): Buku?

    @Insert
    suspend fun tambah(buku: Buku): Long

    @Update
    suspend fun ubah(buku: Buku)

    @Delete
    suspend fun hapus(buku: Buku)
}
