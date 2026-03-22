package com.example.lab6

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHandler(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_VERSION = 1
        private const val DATABASE_NAME = "NotesManager"
        private const val TABLE_NOTES = "TBL_NOTES"
        private const val KEY_ID = "Id"
        private const val KEY_CONTENT = "Content"
    }

    override fun onCreate(db: SQLiteDatabase?) {
        val createTable = ("CREATE TABLE " + TABLE_NOTES + "("
                + KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + KEY_CONTENT + " TEXT" + ")")
        db?.execSQL(createTable)
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        db?.execSQL("DROP TABLE IF EXISTS $TABLE_NOTES")
        onCreate(db)
    }

    fun addNote(content: String) {
        val db = this.writableDatabase
        val values = ContentValues()
        values.put(KEY_CONTENT, content)
        db.insert(TABLE_NOTES, null, values)
        db.close()
    }

    fun getAllNotes(): List<Pair<Int, String>> {
        val noteList = mutableListOf<Pair<Int, String>>()
        val selectQuery = "SELECT * FROM $TABLE_NOTES"
        val db = this.readableDatabase
        val cursor = db.rawQuery(selectQuery, null)

        if (cursor.moveToFirst()) {
            do {
                val id = cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ID))
                val content = cursor.getString(cursor.getColumnIndexOrThrow(KEY_CONTENT))
                noteList.add(Pair(id, content))
            } while (cursor.moveToNext())
        }
        cursor.close()
        db.close()
        return noteList
    }

    fun deleteNote(id: Int) {
        val db = this.writableDatabase
        db.delete(TABLE_NOTES, "$KEY_ID = ?", arrayOf(id.toString()))
        db.close()
    }
}
