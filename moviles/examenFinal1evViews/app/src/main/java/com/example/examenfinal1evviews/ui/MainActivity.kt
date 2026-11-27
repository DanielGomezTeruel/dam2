package com.example.examenfinal1evviews.ui

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.examenfinal1evviews.R
import com.example.examenfinal1evviews.databinding.ActivityMainBinding
import com.example.examenfinal1evviews.di.AppModule
import com.example.examenfinal1evviews.domain.model.Libro
import kotlin.getValue

class MainActivity : AppCompatActivity() {

    private val mainViewModel: MainViewModel by viewModels {
        MainViewModelFactory(
            AppModule.addLibroUseCase,
            AppModule.cargarPersonasUseCase,
            AppModule.deleteLibroUseCase,
            AppModule.deletePersonaUseCase,
            AppModule.selectLibroUseCase,
            AppModule.selectPersonaUseCase,
        )
    }

    private val binding: ActivityMainBinding by lazy { ActivityMainBinding.inflate(layoutInflater) }

    private lateinit var personaAdapter : PersonaAdapter
    private lateinit var libroAdapter: LibroAdapter


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()


        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        configRecyclerPersona()
        configRecyclerLibro()

        observarEstado()

        setupEventos()

    }

    private fun configRecyclerPersona() {
        binding.listadoPersonas.layoutManager = LinearLayoutManager(this)

        personaAdapter = PersonaAdapter({mainViewModel.handleSelectPersona(it)})
        binding.listadoPersonas.adapter = personaAdapter

    }

    private fun configRecyclerLibro() {
        binding.listadoLibros.layoutManager = LinearLayoutManager(this)

        libroAdapter = LibroAdapter({mainViewModel.handleSelectLibro(it)})
        binding.listadoLibros.adapter = libroAdapter

    }

    private fun setupEventos() {

        binding.buttonAdd.setOnClickListener {
            val libro = Libro(
                binding.textInputTitulo.editText?.text.toString(),
                binding.textInputAutor.editText?.text.toString(),
                binding.textInputGenero.editText?.text.toString(),
                binding.libroLeidoCheckBox.isChecked,
                false,
            )
            mainViewModel.handleAddLibro()
        }

        binding.buttonDelete.setOnClickListener {
            mainViewModel.handleDeleteLibro()
        }

    }

    private fun observarEstado() {
        mainViewModel.state.observe(this,{state ->

            state?.personas.let{
                personaAdapter.submitList(it)
            }


            state?.libros.let{
                libroAdapter.submitList(it)
            }

            state?.error?.let{
                Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
            }
        })
    }
}