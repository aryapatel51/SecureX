package com.example.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface SecureNoteDao {
    @Query("SELECT * FROM secure_notes ORDER BY createdAt DESC")
    fun getAllNotes(): Flow<List<SecureNote>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNote(note: SecureNote)

    @Delete
    suspend fun deleteNote(note: SecureNote)

    @Query("DELETE FROM secure_notes WHERE id = :id")
    suspend fun deleteNoteById(id: Int)
}
