package com.example.examenfinal1evviews.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.examenfinal1evviews.databinding.ItemLibroBinding
import com.example.examenfinal1evviews.domain.model.Libro


class LibroAdapter (
    val selectLibro : (Libro) -> Unit,
)
    : ListAdapter<Libro, LibroAdapter.LibroViewHolder>(LibroDiffCallback()) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): LibroViewHolder {
        val binding = ItemLibroBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return LibroViewHolder(binding, selectLibro)
    }

    override fun onBindViewHolder(
        holder: LibroViewHolder,
        position: Int
    ) {
        holder.bind(getItem(position))
    }

class LibroViewHolder(
    private val binding: ItemLibroBinding,
    private val onClickSelect : (Libro) -> Unit,

    ): RecyclerView.ViewHolder(binding.root)
{
    fun bind(libro: Libro) {
        with(binding) {
//            nombreAlumno.text = "${alumno.nombre} ${alumno.apellidos}"
//            cursoAlumno.text = alumno.curso
//            edadAlumno.text = "${alumno.edad} años  "
//            emailAlumno.text = alumno.email
//            if(alumno.activo){
//                activoAlumno.text = "Activo"
//            }
//            else{
//                activoAlumno.text = "Inactivo"
//            }
//            if(alumno.selected){
//                selectedAlumno.text = "Selected"
//            }
//
//            if(!alumno.selected){
//                selectedAlumno.text = ""
//            }
//
//            root.setOnClickListener {
//                onClickSelect(alumno)
//            }
        }
    }

}


}


class LibroDiffCallback : DiffUtil.ItemCallback<Libro>() {
    override fun areItemsTheSame(oldItem: Libro, newItem: Libro): Boolean =
        oldItem.titulo == newItem.titulo

    override fun areContentsTheSame(oldItem: Libro, newItem: Libro): Boolean =
        oldItem == newItem
}