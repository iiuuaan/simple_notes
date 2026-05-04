package com.example.simple_notes.ui

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import androidx.cardview.widget.CardView
import androidx.core.content.ContextCompat
import com.example.simple_notes.R
import com.example.simple_notes.room.Note
import androidx.core.graphics.toColorInt

class NoteAdapter(private var noteList: List<Note>) :
    RecyclerView.Adapter<NoteAdapter.NoteViewHolder>() {

    class NoteViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitle: TextView = itemView.findViewById(R.id.tvTitle)
        val tvContent: TextView = itemView.findViewById(R.id.tvContent)
        val tvCategory: TextView = itemView.findViewById(R.id.tvCategory)
        val cardView: CardView = itemView as CardView
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoteViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_note, parent, false)
        return NoteViewHolder(view)
    }

    override fun onBindViewHolder(holder: NoteViewHolder, position: Int) {
        val note = noteList[position]

        // Set data ke view
        holder.tvTitle.text = note.title
        holder.tvContent.text = note.content
        holder.tvCategory.text = note.category

        // Warna kategori (biar menarik)
        when (note.category) {
            "Kuliah" -> holder.tvCategory.setBackgroundResource(R.drawable.bg_category_kuliah)
            "Pribadi" -> holder.tvCategory.setBackgroundResource(R.drawable.bg_category_pribadi)
            "Ide" -> holder.tvCategory.setBackgroundResource(R.drawable.bg_category_ide)
            else -> holder.tvCategory.setBackgroundResource(R.drawable.bg_category_default)
        }
    }

    override fun getItemCount(): Int = noteList.size

    // Update data (penting saat refresh)
    fun updateData(newList: List<Note>) {
        noteList = newList
        notifyDataSetChanged()
    }
}
