package com.example.simple_notes.ui

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.simple_notes.databinding.ActivityInputBinding
import com.example.simple_notes.room.Note
import com.example.simple_notes.room.NoteDatabase


class InputActivity : AppCompatActivity() {

    private lateinit var binding: ActivityInputBinding
    private lateinit var db: NoteDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityInputBinding.inflate(layoutInflater)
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

        // Setup Spinner (Kategori)
        val categories = arrayOf("Kuliah", "Pribadi", "Ide")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, categories)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerCategory.adapter = adapter

        // Tombol Simpan
        binding.btnSave.setOnClickListener {
            saveNote()
        }
    }

    private fun saveNote() {
        val title = binding.etTitle.text.toString().trim()
        val content = binding.etContent.text.toString().trim()
        val category = binding.spinnerCategory.selectedItem.toString()

        // Validasi
        if (title.isEmpty() || content.isEmpty()) {
            Toast.makeText(this, "Semua field harus diisi!", Toast.LENGTH_SHORT).show()
            return
        }

        // Simpan ke database
        val note = Note(
            title = title,
            content = content,
            category = category
        )

        db.noteDao().insert(note)

        Toast.makeText(this, "Catatan berhasil disimpan!", Toast.LENGTH_SHORT).show()

        // Kembali ke MainActivity
        finish()
    }
}