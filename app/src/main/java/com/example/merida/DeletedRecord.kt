package com.example.merida

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "deleted_records")
data class DeletedRecord(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val originalRecordId: Int,
    val name: String
)
