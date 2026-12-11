package com.example.librix

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class LibroAdapter(
    private var libros: List<Libro>,
    private val onEditClick: (Libro) -> Unit,
    private val onDeleteClick: (Libro) -> Unit
) : RecyclerView.Adapter<LibroAdapter.LibroViewHolder>() {

    class LibroViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvTitulo: TextView = view.findViewById(R.id.tvTitulo)
        val tvAutor: TextView = view.findViewById(R.id.tvAutor)
        val tvGenero: TextView = view.findViewById(R.id.tvGenero)
        val tvDescripcion: TextView = view.findViewById(R.id.tvDescripcion)
        val btnEditar: ImageButton = view.findViewById(R.id.btnEditar)
        val btnEliminar: ImageButton = view.findViewById(R.id.btnEliminar)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LibroViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_libro, parent, false)
        return LibroViewHolder(view)
    }

    override fun onBindViewHolder(holder: LibroViewHolder, position: Int) {
        val libro = libros[position]
        holder.tvTitulo.text = libro.titulo
        holder.tvAutor.text = libro.autor
        holder.tvGenero.text = libro.genero
        holder.tvDescripcion.text = libro.descripcion

        holder.btnEditar.setOnClickListener { onEditClick(libro) }
        holder.btnEliminar.setOnClickListener { onDeleteClick(libro) }
    }

    override fun getItemCount(): Int = libros.size

    fun actualizarLista(nuevaLista: List<Libro>) {
        libros = nuevaLista
        notifyDataSetChanged()
    }
}
