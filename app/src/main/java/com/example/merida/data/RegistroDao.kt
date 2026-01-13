package com.example.merida.data

import androidx.room.*

@Dao
interface RegistroDao {
    @Insert
    suspend fun inserir(registro: Registro)

    @Query("SELECT * FROM registro_table")
    suspend fun getTodos(): List<Registro>
}
