package com.example.notesapp

import com.google.firebase.Timestamp

data class Note(
    var id: String ="",
    var title: String="",
    var body: String="",
    var timestamp: Long = System.currentTimeMillis()

)