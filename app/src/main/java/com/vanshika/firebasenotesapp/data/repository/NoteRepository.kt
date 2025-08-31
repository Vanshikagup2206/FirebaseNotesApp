package com.vanshika.firebasenotesapp.data.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.vanshika.firebasenotesapp.data.model.Note

class NoteRepository {
    private val db = FirebaseFirestore.getInstance()
    private val userId = FirebaseAuth.getInstance().currentUser?.uid

    private fun notesRef() = db.collection("users").document(userId ?: "").collection("notes")

    fun getNotes(onResult: (List<Note>) -> Unit) {
        notesRef().get().addOnSuccessListener { snapshot ->
            val notes = snapshot.map { it.toObject(Note::class.java).copy(id = it.id) }
            onResult(notes)
        }
    }

    fun addNote(note: Note, onComplete: (Boolean) -> Unit) {
        notesRef().add(note).addOnCompleteListener {
            onComplete(it.isSuccessful)
        }
    }

    fun deleteNote(note: Note, onComplete: (Boolean) -> Unit) {
        notesRef().document(note.id).delete().addOnCompleteListener {
            onComplete(it.isSuccessful)
        }
    }

    fun updateNote(note: Note, onComplete: (Boolean) -> Unit) {
        notesRef().document(note.id).set(note).addOnCompleteListener {
            onComplete(it.isSuccessful)
        }
    }
}