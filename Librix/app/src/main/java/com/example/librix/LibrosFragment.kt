package com.example.librix

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.textfield.TextInputEditText

class LibrosFragment : Fragment() {

    private lateinit var dbHelper: BibliotecaDbHelper
    private lateinit var adapter: LibroAdapter
    private var listaLibros = listOf<Libro>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_libros, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        dbHelper = BibliotecaDbHelper(requireContext())

        val rvLibros = view.findViewById<RecyclerView>(R.id.rvLibros)
        val etBuscar = view.findViewById<TextInputEditText>(R.id.etBuscar)
        val btnOrdenAZ = view.findViewById<Button>(R.id.btnOrdenAZ)

        rvLibros.layoutManager = LinearLayoutManager(requireContext())

        listaLibros = dbHelper.obtenerLibros()

        adapter = LibroAdapter(
            listaLibros,
            onEditClick = { libro ->
                val editarFragment = EditarFragment.newInstance(libro.isbn)
                parentFragmentManager.beginTransaction()
                    .replace(R.id.contenedorFragments, editarFragment)
                    .commit()
            },
            onDeleteClick = { libro ->
                AlertDialog.Builder(requireContext())
                    .setTitle("Eliminar libro")
                    .setMessage("¿Estás seguro de que deseas eliminar el libro \"${libro.titulo}\"?")
                    .setPositiveButton("Sí") { _, _ ->
                        val filas = dbHelper.eliminarLibro(libro.isbn)
                        if (filas > 0) {
                            Toast.makeText(requireContext(), "Libro eliminado", Toast.LENGTH_SHORT).show()
                            listaLibros = dbHelper.obtenerLibros()
                            filtrarYActualizar(etBuscar.text.toString())
                        } else {
                            Toast.makeText(requireContext(), "Error al eliminar el libro", Toast.LENGTH_SHORT).show()
                        }
                    }
                    .setNegativeButton("Cancelar", null)
                    .show()
            }
        )

        rvLibros.adapter = adapter

        etBuscar.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                filtrarYActualizar(s.toString())
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        btnOrdenAZ.setOnClickListener {
            val baseLista = if (etBuscar.text.toString().isEmpty()) {
                listaLibros
            } else {
                listaLibros.filter {
                    it.titulo.contains(etBuscar.text.toString(), true) || it.autor.contains(etBuscar.text.toString(), true)
                }
            }
            val listaOrdenada = baseLista.sortedBy { it.titulo.lowercase() }
            adapter.actualizarLista(listaOrdenada)
        }
    }

    private fun filtrarYActualizar(query: String) {
        val filtrada = if (query.isEmpty()) {
            listaLibros
        } else {
            listaLibros.filter {
                it.titulo.contains(query, true) || it.autor.contains(query, true)
            }
        }
        adapter.actualizarLista(filtrada)
    }
}
