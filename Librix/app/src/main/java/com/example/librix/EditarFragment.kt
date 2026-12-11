package com.example.librix

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import com.google.android.material.textfield.TextInputEditText

private const val ARG_ISBN = "isbn"

class EditarFragment : Fragment() {
    private var isbn: String? = null
    private lateinit var dbHelper: BibliotecaDbHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            isbn = it.getString(ARG_ISBN)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_editar, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        dbHelper = BibliotecaDbHelper(requireContext())

        val etIsbn = view.findViewById<TextInputEditText>(R.id.etIsbn)
        val etTitulo = view.findViewById<TextInputEditText>(R.id.etTitulo)
        val etAutor = view.findViewById<TextInputEditText>(R.id.etAutor)
        val etGenero = view.findViewById<TextInputEditText>(R.id.etGenero)
        val etDescripcion = view.findViewById<TextInputEditText>(R.id.etDescripcion)
        val btnActualizar = view.findViewById<Button>(R.id.btnActualizar)
        val btnCancelar = view.findViewById<Button>(R.id.btnCancelar)

        isbn?.let { isbnVal ->
            val libro = dbHelper.obtenerLibroPorIsbn(isbnVal)
            libro?.let {
                etIsbn.setText(it.isbn)
                etTitulo.setText(it.titulo)
                etAutor.setText(it.autor)
                etGenero.setText(it.genero)
                etDescripcion.setText(it.descripcion)
            }
        }

        etIsbn.isEnabled = false

        btnActualizar.setOnClickListener {
            val titulo = etTitulo.text.toString().trim()
            val autor = etAutor.text.toString().trim()
            val genero = etGenero.text.toString().trim()
            val descripcion = etDescripcion.text.toString().trim()

            if (titulo.isEmpty() || autor.isEmpty() || genero.isEmpty() || descripcion.isEmpty()) {
                Toast.makeText(requireContext(), "Por favor, completa todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            isbn?.let { isbnVal ->
                val libroActualizado = Libro(isbnVal, titulo, autor, genero, descripcion)
                val filas = dbHelper.actualizarLibro(libroActualizado)

                if (filas > 0) {
                    Toast.makeText(requireContext(), "Libro actualizado exitosamente", Toast.LENGTH_SHORT).show()
                    parentFragmentManager.beginTransaction()
                        .replace(R.id.contenedorFragments, LibrosFragment())
                        .commit()
                } else {
                    Toast.makeText(requireContext(), "Error al actualizar el libro", Toast.LENGTH_SHORT).show()
                }
            }
        }

        btnCancelar.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.contenedorFragments, LibrosFragment())
                .commit()
        }
    }

    companion object {
        @JvmStatic
        fun newInstance(isbn: String) =
            EditarFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_ISBN, isbn)
                }
            }
    }
}
