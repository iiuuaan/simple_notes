package com.example.simple_notes

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.simple_notes.databinding.ActivityMainBinding
import com.example.simple_notes.room.NoteDatabase
import com.example.simple_notes.ui.InputActivity
import com.example.simple_notes.ui.NoteAdapter

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var noteAdapter: NoteAdapter
    private lateinit var db: NoteDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )
            insets
        }

        // Inisialisasi DB
        db = NoteDatabase.getInstance(this)

        // Setup RecyclerView
        noteAdapter = NoteAdapter(emptyList())
        binding.recyclerViewNotes.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewNotes.adapter = noteAdapter

        // Tombol tambah
        binding.fabAddNote.setOnClickListener {
            startActivity(Intent(this, InputActivity::class.java))
        }

        // Load data pertama kali
        loadNotes()
    }

    override fun onResume() {
        super.onResume()
        // Refresh data setiap kembali dari InputActivity
        loadNotes()
    }

    private fun loadNotes() {
        val notes = db.noteDao().getAllNotes()
        noteAdapter.updateData(notes)
    }
}
