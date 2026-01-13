package com.example.merida.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "registro_table")
data class Registro(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val conteudo: String
)
