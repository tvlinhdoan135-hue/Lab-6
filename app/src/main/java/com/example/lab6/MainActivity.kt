package com.example.lab6

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var dbHandler: DatabaseHandler
    private lateinit var etNote: EditText
    private lateinit var btnSave: Button
    private lateinit var lvNotes: ListView
    private lateinit var adapter: ArrayAdapter<String>
    private var notesList = mutableListOf<Pair<Int, String>>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        dbHandler = DatabaseHandler(this)
        etNote = findViewById(R.id.etNote)
        btnSave = findViewById(R.id.btnSave)
        lvNotes = findViewById(R.id.lvNotes)

        refreshNotesList()

        btnSave.setOnClickListener {
            val content = etNote.text.toString().trim()
            if (content.isNotEmpty()) {
                dbHandler.addNote(content)
                etNote.text.clear()
                refreshNotesList()
                Toast.makeText(this, "Đã lưu ghi chú", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Vui lòng nhập nội dung", Toast.LENGTH_SHORT).show()
            }
        }

        lvNotes.setOnItemLongClickListener { _, _, position, _ ->
            val noteId = notesList[position].first
            dbHandler.deleteNote(noteId)
            refreshNotesList()
            Toast.makeText(this, "Đã xóa ghi chú", Toast.LENGTH_SHORT).show()
            true
        }
    }

    private fun refreshNotesList() {
        notesList = dbHandler.getAllNotes().toMutableList()
        val displayList = notesList.map { it.second }
        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, displayList)
        lvNotes.adapter = adapter
    }
}
