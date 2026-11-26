package com.ikmal.bukuku.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/** Satu baris tabel "buku" di database Room. */
@Entity(tableName = "buku")
data class Buku(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val judul: String,
    val penulis: String,
    val kategori: String,
    val sudahDibaca: Boolean = false
)
