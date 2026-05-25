package com.example.data

import kotlinx.coroutines.flow.Flow

class NoteRepository(private val secureNoteDao: SecureNoteDao) {
    val allNotes: Flow<List<SecureNote>> = secureNoteDao.getAllNotes()

    suspend fun insert(note: SecureNote) {
        secureNoteDao.insertNote(note)
    }

    suspend fun delete(note: SecureNote) {
        secureNoteDao.deleteNote(note)
    }

    suspend fun deleteById(id: Int) {
        secureNoteDao.deleteNoteById(id)
    }
}
