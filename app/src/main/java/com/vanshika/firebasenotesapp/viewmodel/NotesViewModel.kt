package com.vanshika.firebasenotesapp.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.vanshika.firebasenotesapp.data.model.Note
import com.vanshika.firebasenotesapp.data.repository.NoteRepository

class NotesViewModel : ViewModel() {
    private val repository = NoteRepository()
    val notes = mutableStateListOf<Note>()

    private fun loadNotes() {
        repository.getNotes {
            notes.clear()
            notes.addAll(it)
        }
    }

    fun addNote(note: Note) {
        repository.addNote(note) { success ->
            if (success) loadNotes()
        }
    }

    fun deleteNote(note: Note) {
        repository.deleteNote(note) { success ->
            if (success) loadNotes()
        }
    }

    fun updateNote(note: Note) {
        repository.updateNote(note) { success ->
            if (success) loadNotes()
        }
    }

}