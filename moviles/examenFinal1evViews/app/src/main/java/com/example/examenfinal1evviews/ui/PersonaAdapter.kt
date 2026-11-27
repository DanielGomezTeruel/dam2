package com.example.examenfinal1evviews.ui


import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.examenfinal1evviews.databinding.ItemPersonaBinding
import com.example.examenfinal1evviews.domain.model.Persona


class PersonaAdapter (
    val selectPersona : (Persona) -> Unit,
)
    : ListAdapter<Persona, PersonaAdapter.PersonaViewHolder>(PersonaDiffCallback()) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PersonaViewHolder {
        val binding = ItemPersonaBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return PersonaViewHolder(binding, selectPersona)
    }

    override fun onBindViewHolder(
        holder: PersonaViewHolder,
        position: Int
    ) {
        holder.bind(getItem(position))
    }

    class PersonaViewHolder(
        private val binding: ItemPersonaBinding,
        private val onClickSelect: (Persona) -> Unit,

        ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(persona: Persona) {
            with(binding) {
                nombrePersona.text = persona.nombre
                numeroLibros.text = " Libros: ${persona.libros.size}"

                root.setOnClickListener {
                    onClickSelect(persona)
                }
            }
        }

    }


    class PersonaDiffCallback : DiffUtil.ItemCallback<Persona>() {
        override fun areItemsTheSame(oldItem: Persona, newItem: Persona): Boolean =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: Persona, newItem: Persona): Boolean =
            oldItem == newItem
    }
}