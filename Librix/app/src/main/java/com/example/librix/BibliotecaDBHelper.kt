package com.example.librix

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class BibliotecaDbHelper(context: Context) :
    SQLiteOpenHelper(context, NOMBRE_BD, null, VERSION_BD) {

    companion object {
        const val NOMBRE_BD = "biblioteca.db"
        const val VERSION_BD = 3

        const val TABLA_LIBROS = "libros"
        const val COL_ISBN = "isbn"
        const val COL_TITULO = "titulo"
        const val COL_AUTOR = "autor"
        const val COL_GENERO = "genero"
        const val COL_DESCRIPCION = "descripcion"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val crearTabla = """
            CREATE TABLE $TABLA_LIBROS (
                $COL_ISBN TEXT PRIMARY KEY,
                $COL_TITULO TEXT NOT NULL,
                $COL_AUTOR TEXT NOT NULL,
                $COL_GENERO TEXT NOT NULL,
                $COL_DESCRIPCION TEXT NOT NULL
            )
        """.trimIndent()
        db.execSQL(crearTabla)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLA_LIBROS")
        onCreate(db)
    }

    fun insertarLibro(libro: Libro): Boolean {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COL_ISBN, libro.isbn)
            put(COL_TITULO, libro.titulo)
            put(COL_AUTOR, libro.autor)
            put(COL_GENERO, libro.genero)
            put(COL_DESCRIPCION, libro.descripcion)
        }
        val resultado = db.insert(TABLA_LIBROS, null, values)
        return resultado != -1L
    }

    fun obtenerLibros(): List<Libro> {
        val lista = mutableListOf<Libro>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM $TABLA_LIBROS", null)
        if (cursor.moveToFirst()) {
            do {
                val isbn = cursor.getString(cursor.getColumnIndexOrThrow(COL_ISBN))
                val titulo = cursor.getString(cursor.getColumnIndexOrThrow(COL_TITULO))
                val autor = cursor.getString(cursor.getColumnIndexOrThrow(COL_AUTOR))
                val genero = cursor.getString(cursor.getColumnIndexOrThrow(COL_GENERO))
                val descripcion = cursor.getString(cursor.getColumnIndexOrThrow(COL_DESCRIPCION))
                lista.add(Libro(isbn, titulo, autor, genero, descripcion))
            } while (cursor.moveToNext())
        }
        cursor.close()
        return lista
    }

    fun obtenerLibroPorIsbn(isbn: String): Libro? {
        val db = readableDatabase
        val cursor = db.query(
            TABLA_LIBROS,
            null,
            "$COL_ISBN = ?",
            arrayOf(isbn),
            null,
            null,
            null
        )
        var libro: Libro? = null
        if (cursor.moveToFirst()) {
            val tit = cursor.getString(cursor.getColumnIndexOrThrow(COL_TITULO))
            val aut = cursor.getString(cursor.getColumnIndexOrThrow(COL_AUTOR))
            val gen = cursor.getString(cursor.getColumnIndexOrThrow(COL_GENERO))
            val desc = cursor.getString(cursor.getColumnIndexOrThrow(COL_DESCRIPCION))
            libro = Libro(isbn, tit, aut, gen, desc)
        }
        cursor.close()
        return libro
    }

    fun actualizarLibro(libro: Libro): Int {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COL_TITULO, libro.titulo)
            put(COL_AUTOR, libro.autor)
            put(COL_GENERO, libro.genero)
            put(COL_DESCRIPCION, libro.descripcion)
        }
        return db.update(TABLA_LIBROS, values, "$COL_ISBN = ?", arrayOf(libro.isbn))
    }

    fun eliminarLibro(isbn: String): Int {
        val db = writableDatabase
        return db.delete(TABLA_LIBROS, "$COL_ISBN = ?", arrayOf(isbn))
    }
}
