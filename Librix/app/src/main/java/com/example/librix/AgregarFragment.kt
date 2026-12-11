package com.example.librix

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import com.google.android.material.textfield.TextInputEditText

class AgregarFragment : Fragment() {

    private lateinit var dbHelper: BibliotecaDbHelper

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_agregar, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        dbHelper = BibliotecaDbHelper(requireContext())

        val etIsbn = view.findViewById<TextInputEditText>(R.id.etIsbn)
        val etTitulo = view.findViewById<TextInputEditText>(R.id.etTitulo)
        val etAutor = view.findViewById<TextInputEditText>(R.id.etAutor)
        val etGenero = view.findViewById<TextInputEditText>(R.id.etGenero)
        val etDescripcion = view.findViewById<TextInputEditText>(R.id.etDescripcion)
        val btnGuardar = view.findViewById<Button>(R.id.btnGuardar)
        val btnCancelar = view.findViewById<Button>(R.id.btnCancelar)

        btnGuardar.setOnClickListener {
            val isbn = etIsbn.text.toString().trim()
            val titulo = etTitulo.text.toString().trim()
            val autor = etAutor.text.toString().trim()
            val genero = etGenero.text.toString().trim()
            val descripcion = etDescripcion.text.toString().trim()

            if (isbn.isEmpty() || titulo.isEmpty() || autor.isEmpty() || genero.isEmpty() || descripcion.isEmpty()) {
                Toast.makeText(requireContext(), "Por favor, completa todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (dbHelper.obtenerLibroPorIsbn(isbn) != null) {
                Toast.makeText(requireContext(), "Ya existe un libro con este ISBN", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val libro = Libro(isbn, titulo, autor, genero, descripcion)
            val exito = dbHelper.insertarLibro(libro)

            if (exito) {
                Toast.makeText(requireContext(), "Libro guardado exitosamente", Toast.LENGTH_SHORT).show()
                parentFragmentManager.beginTransaction()
                    .replace(R.id.contenedorFragments, LibrosFragment())
                    .commit()
            } else {
                Toast.makeText(requireContext(), "Error al guardar el libro", Toast.LENGTH_SHORT).show()
            }
        }

        btnCancelar.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.contenedorFragments, LibrosFragment())
                .commit()
        }
    }
}
