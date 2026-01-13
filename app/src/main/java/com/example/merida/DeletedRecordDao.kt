package com.example.merida

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface DeletedRecordDao {
    @Insert
    suspend fun insert(deletedRecord: DeletedRecord)

    @Query("SELECT * FROM deleted_records")
    suspend fun getAllDeleted(): List<DeletedRecord>
}
