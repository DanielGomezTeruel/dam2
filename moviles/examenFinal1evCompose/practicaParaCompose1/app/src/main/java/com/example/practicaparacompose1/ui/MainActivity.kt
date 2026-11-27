package com.example.practicaparacompose1.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.practicaparacompose1.R
import com.example.practicaparacompose1.di.AppModule
import com.example.practicaparacompose1.domain.model.Libro
import com.example.practicaparacompose1.domain.model.Persona
import com.example.practicaparacompose1.ui.theme.AppTheme
import com.example.practicaparacompose1.ui.theme.errorLight
import com.example.practicaparacompose1.ui.theme.onPrimaryDark
import com.example.practicaparacompose1.ui.theme.onPrimaryLight
import com.example.practicaparacompose1.ui.theme.onSecondaryDark
import com.example.practicaparacompose1.ui.theme.primaryDark
import com.example.practicaparacompose1.ui.theme.primaryLight
import com.example.practicaparacompose1.ui.theme.secondaryDark
import com.example.practicaparacompose1.ui.theme.secondaryLight
import kotlinx.coroutines.launch


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppTheme {
                MainPantalla()


            }
        }
    }
}

@Composable
fun MainPantalla(
    viewModel: MainViewModel = viewModel(
        factory = MainViewModelFactory(
            AppModule.addLibroUseCase,
            AppModule.cargarPersonasUseCase,
            AppModule.deleteLibroUseCase,
            AppModule.deletePersonaUseCase,
            AppModule.changeLeidoUseCase,
        ),
    )
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    val snackbarHostState = remember() { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    LaunchedEffect(state.error) {
        state.error?.let { error ->
            scope.launch {
                snackbarHostState.showSnackbar(error)
            }
            viewModel.limpiarError()
        }
    }
    MainPantallaContent(
        state = state,
        snackbarHostState = snackbarHostState,
        onDeletePersona = viewModel::handleDeletePersona,
        onDeleteLibro = viewModel::handleDeleteLibro,
        onSelectPersona = viewModel::handleSelectPersona,
        onSelectLibro = viewModel::handleSelectLibro,
        onChangeLibro = viewModel::handleChangeLibro,
        onAddLibro = viewModel::handleAddLibro,
        onChangeLeido = viewModel::handleChangeLeido,
    )

}

@Composable
fun MainPantallaContent(
    state: MainState,
    snackbarHostState: SnackbarHostState,
    onDeletePersona: () -> Unit,
    onDeleteLibro: (Libro) -> Unit,
    onSelectPersona: (Persona) -> Unit,
    onSelectLibro: (Libro) -> Unit,
    onChangeLibro: (Libro) -> Unit,
    onAddLibro: () -> Unit,
    onChangeLeido: (Libro, Boolean) -> Unit,
    ) {

    Scaffold(
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            Row(
                modifier = Modifier
                    .weight(0.1F)
                    .fillMaxWidth()
                    .background(primaryLight),
                verticalAlignment = Alignment.CenterVertically,

                ) {
                Icon(
                    painter = painterResource(id = R.drawable.baseline_school_24),
                    contentDescription = "GestionAlumnosIcon",
                    modifier = Modifier
                        .size(48.dp)
                        .weight(0.25F),
                    tint = Color.White,

                    )
                Text(
                    modifier = Modifier.weight(0.75F),
                    text = "Gestión de alumnos",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                )
            }
            Column(Modifier
                .fillMaxSize()
                .weight(0.2F)) {
                Row(
                    modifier = Modifier.weight(0.25F),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.baseline_school_24),
                        contentDescription = "GestionAlumnosIcon",
                        modifier = Modifier
                            .size(32.dp)
                            .weight(0.2F),
                        tint = primaryDark,
                    )
                    Text(
                        modifier = Modifier.weight(0.45F),
                        text = "Personas",
                    )
                    Button(
                        onClick = onDeletePersona,
                        modifier = Modifier.weight(0.35F),
                        contentPadding = PaddingValues.Zero
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                painter = painterResource(id = R.drawable.baseline_school_24),
                                contentDescription = "GestionAlumnosIcon",
                                modifier = Modifier.size(16.dp).weight(0.3F),
                                tint = primaryDark,
                            )
                            Text(
                                modifier = Modifier.weight(0.7F),
                                text = "Borrar persona",
                                fontSize = 12.sp,
                                maxLines = 1,
                            )
                        }
                    }
                }
                Row(Modifier
                    .fillMaxSize()
                    .weight(0.65F)) {
                    RecyclerPersonas(
                        personas = state.personas,
                        personaSeleccionada = state.personaSeleccionada,
                        onSelectPersona = onSelectPersona,
                    )
                }

            }
            Row(
                modifier = Modifier.weight(0.40F),
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row() {

                    }
                    RecyclerLibros(
                        personaSeleccionada = state.personaSeleccionada,
                        libroSeleccionado = state.libroSeleccionado,
                        onSelectLibro = onSelectLibro,
                        onDeleteLibro = onDeleteLibro,
                        onChangeLeido = onChangeLeido
                    )
                }
            }
            //Añadir form
            Row(
                modifier = Modifier.weight(0.4F),
            ) {
                Formulario(
                    state = state,
                    onChangeLibro = onChangeLibro,
                    onAddLibro = onAddLibro,


                    )

            }
        }
    }
}


@Composable
fun Formulario(
    state: MainState,
    onChangeLibro: (Libro) -> Unit,
    onAddLibro: () -> Unit,
) {
    Column() {
        Row(
            modifier = Modifier.weight(0.15F),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(id = R.drawable.baseline_school_24),
                contentDescription = "GestionAlumnosIcon",
                modifier = Modifier
                    .size(48.dp)
                    .weight(0.25F),
                tint = errorLight,

                )
            Text(
                modifier = Modifier.weight(0.75F),
                text = "Añadir un libro",
                fontWeight = FontWeight.Bold,
                color = primaryDark
            )
        }
        Row(Modifier.weight(0.23F)) {
            Column(modifier = Modifier
                .weight(0.5F)
                .padding(horizontal = 12.dp)) {
                Row() {
                    Text("Titulo del libro")
                }
                Row() {
                    TextField(
                        value = state.libro.titulo,
                        onValueChange = { titulo: String -> onChangeLibro(state.libro.copy(titulo = titulo)) },
                        textStyle = TextStyle(fontSize = 16.sp),
                    )
                }
            }
            Column(modifier = Modifier
                .weight(0.5F)
                .padding(horizontal = 12.dp)) {
                Row() {
                    Text("Autor")
                }
                Row() {
                    TextField(
                        value = state.libro.autor,
                        onValueChange = { autor: String ->
                            onChangeLibro(
                                state.libro.copy(
                                    autor = autor
                                )
                            )
                        },
                        textStyle = TextStyle(fontSize = 16.sp),

                        )
                }
            }
        }

        Row(
            Modifier.weight(0.3F),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(Modifier.weight(0.25F)) {
                Checkbox(
                    checked = state.libro.leido,
                    onCheckedChange = { checked: Boolean -> onChangeLibro(state.libro.copy(leido = checked)) },

                    )
                Text(
                    text = "¿Lo has leído?",
                    modifier = Modifier.weight(0.3F),
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold

                )
            }
            Row(
                Modifier.weight(0.8F),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Género: ",
                    modifier = Modifier.weight(0.2F),
                    fontSize = 12.sp
                )

                RadioButton(
                    modifier = Modifier.weight(0.1F),
                    selected = state.libro.genero == "Fantasía",
                    onClick = { onChangeLibro(state.libro.copy(genero = "Fantasía")) },
                )
                Text(
                    text = "Fantasía  ",
                    modifier = Modifier.weight(0.2F),
                    fontSize = 12.sp
                )
                RadioButton(
                    modifier = Modifier.weight(0.1F),
                    selected = state.libro.genero == "Ciencia ficción",
                    onClick = { onChangeLibro(state.libro.copy(genero = "Ciencia ficción")) },
                )
                Text(
                    text = "Ciencia ficción  ",
                    modifier = Modifier.weight(0.2F),
                    fontSize = 12.sp
                )

                RadioButton(
                    modifier = Modifier.weight(0.1F),
                    selected = state.libro.genero == "Aventura",
                    onClick = { onChangeLibro(state.libro.copy(genero = "Aventura")) },
                )
                Text(
                    text = "Aventura  ",
                    modifier = Modifier.weight(0.2F),
                    fontSize = 12.sp
                )


            }
        }

        Row(
            modifier = Modifier
                .padding(vertical = 16.dp)
                .weight(0.25F),
        ) {
            Row(Modifier.weight(0.65F)) { }
            Button(
                modifier = Modifier.weight(0.3F),
                onClick = {
                    onAddLibro()
                }
            ) {
                Text("Añadir un libro")
            }
            Row(Modifier.weight(0.05F)) { }
        }

    }
}


@Composable
fun RecyclerPersonas(
    personas: List<Persona>,
    personaSeleccionada: Persona?,
    onSelectPersona: (Persona) -> Unit
) {
    LazyRow(
        horizontalArrangement = Arrangement.SpaceEvenly,
        modifier = Modifier
            .fillMaxSize()
    ) {
        items(
            items = personas,
            key = { persona -> persona.id }
        ) { persona ->
            ItemPersona(
                persona = persona,
                personaIsSeleccionada = persona == personaSeleccionada,
                onSelectPersona = onSelectPersona
            )
        }
    }
}

@Composable
fun ItemPersona(
    persona: Persona,
    personaIsSeleccionada: Boolean,
    onSelectPersona: (Persona) -> Unit
) {

    Card(
        border = if (personaIsSeleccionada) {
            BorderStroke(2.dp, primaryLight)
        } else {
            BorderStroke(2.dp, primaryDark)
        },
        onClick = { onSelectPersona(persona) }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(6.dp),
        ) {
            Button(
                onClick = { Unit },
                shape = CircleShape,
                modifier = Modifier
                    .size(48.dp)
                    .weight(0.5F)
            ) {
                Text(
                    text = persona.nombre[0].toString(),
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            }
            Text(
                text = persona.nombre,
                textAlign = TextAlign.Center,
                modifier = Modifier.weight(0.25F)
            )

            Text(
                text = "${persona.libros.size} libros",
                fontSize = 12.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.weight(0.25F)
            )
        }
    }
}

@Composable
fun RecyclerLibros(
    personaSeleccionada: Persona?,
    libroSeleccionado: Libro?,
    onSelectLibro: (Libro) -> Unit,
    onDeleteLibro: (Libro) -> Unit,
    onChangeLeido: (Libro, Boolean) -> Unit,
) {
    if (personaSeleccionada != null) {
        Row(){
            Icon(
                painter = painterResource(id = R.drawable.baseline_school_24),
                contentDescription = "GestionAlumnosIcon",
                modifier = Modifier.size(20.dp).weight(0.15F),
                tint = primaryDark,
            )
            Text(
                modifier = Modifier.weight(0.85F),
                text = "Lista de ${personaSeleccionada.nombre}",
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
            )
        }
        LazyColumn(
            verticalArrangement = Arrangement.SpaceEvenly,
            modifier = Modifier
                .fillMaxWidth()
        ) {
            items(
                items = personaSeleccionada.libros,
                key = { libro -> libro.titulo }
            ) { libro ->

                ItemLibro(
                    libro = libro,
                    isSelected = libro == libroSeleccionado,
                    onSelectLibro = onSelectLibro,
                    onDeleteLibro = onDeleteLibro,
                    onChangeLeido = onChangeLeido,
                )
            }
        }
    } else {
        Text("No hay persona seleccionada")
    }
}

@Composable
fun ItemLibro(
    libro: Libro,
    isSelected: Boolean,
    onSelectLibro: (Libro) -> Unit,
    onDeleteLibro: (Libro) -> Unit,
    onChangeLeido: (Libro, Boolean) -> Unit,
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onSelectLibro(libro)
            },

        colors = CardColors(
            containerColor = if (isSelected) {
                secondaryLight
            } else {
                primaryLight
            },
            contentColor = onPrimaryLight,
            disabledContentColor = primaryLight,
            disabledContainerColor = primaryLight,
        ),


        ) {
        Column(Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = { Unit },
                    shape = CircleShape,
                    modifier = Modifier.weight(0.2F)

                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.baseline_school_24),
                        contentDescription = "Libro",
                        modifier = Modifier.size(32.dp),
                        tint = Color.White,

                        )
                }
                Column(Modifier.weight(0.6F)) {
                    Text(
                        text = libro.titulo,
                        fontWeight = FontWeight.Bold,
                    )
                    Text(
                        libro.autor,

                        )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Card(
                            modifier = Modifier.weight(0.3F),
                            colors = CardColors(
                                containerColor = if (libro.leido) {
                                    primaryDark
                                } else {
                                    secondaryDark
                                },
                                contentColor = if (libro.leido) {
                                    onPrimaryDark
                                } else {
                                    onSecondaryDark
                                },
                                disabledContentColor = onSecondaryDark,
                                disabledContainerColor = onSecondaryDark,

                                ),
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Checkbox(
                                    modifier = Modifier.weight(0.3F),
                                    checked = libro.leido,
                                    onCheckedChange = { onChangeLeido(libro, it)}
                                )

                                Text(
                                    modifier = Modifier.weight(0.6F),
                                    text =
                                        if (libro.leido) {
                                            "Leído"
                                        } else {
                                            "No leído"
                                        },
                                    fontSize = 10.sp,
                                )
                            }
                        }
                        Text(
                            modifier = Modifier.weight(0.6F),
                            text = " | " + libro.genero,
                        )
                    }
                }
                Column(modifier = Modifier
                    .fillMaxSize()
                    .weight(0.25F)) {
                    if (isSelected) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                painter = painterResource(id = R.drawable.baseline_school_24),
                                contentDescription = "GestionAlumnosIcon",
                                modifier = Modifier.weight(0.25F),
                                tint = Color.White,
                                )


                            IconButton(
                                onClick = { onDeleteLibro(libro) },
                            ){
                                Icon(
                                    painter = painterResource(id = R.drawable.baseline_school_24),
                                    contentDescription = "GestionAlumnosIcon",
                                    modifier = Modifier.weight(0.25F),
                                    tint = errorLight,
                                )
                            }

                        }

                    }

                }

            }

        }
    }
}


@Preview(showBackground = true)
@Composable
fun MainPantallaPreview() {
    AppTheme {
        MainPantallaContent(
            state = MainState(
                personas = mutableListOf(
                    Persona(
                        id = 1,
                        nombre = "Lucía",
                        libros = mutableListOf(
                            Libro(
                                titulo = "El nombre del viento",
                                autor = "Patrick Rothfuss",
                                genero = "Fantasía",
                                leido = true,
                            ),
                            Libro(
                                titulo = "Dune",
                                autor = "Frank Herbert",
                                genero = "Ciencia ficción",
                                leido = false,
                            ),
                            Libro(
                                titulo = "Fundacion",
                                autor = "Isaac Asimov",
                                genero = "Aventura",
                                leido = true,
                            ),
                            Libro(
                                titulo = "El Hobbit",
                                autor = "J.R.R. Tolkien",
                                genero = "Fantasía",
                                leido = false,
                            ),
                            Libro(
                                titulo = "Neuromante",
                                autor = "William Gibson",
                                genero = "Aventura",
                                leido = true,
                            ),
                        ),
                    ),
                    Persona(
                        id = 2,
                        nombre = "Marco",
                        libros = mutableListOf(
                            Libro(
                                titulo = "Dune",
                                autor = "Frank Herbert",
                                genero = "Ciencia ficción",
                                leido = false,
                            ),
                            Libro(
                                titulo = "El libro del desasosiego",
                                autor = "Fernando Pessoa",
                                genero = "Lírica",
                                leido = true,
                            ),
                            Libro(
                                titulo = "Fundacion",
                                autor = "Isaac Asimov",
                                genero = "Aventura",
                                leido = true,
                            ),
                            Libro(
                                titulo = "El Hobbit",
                                autor = "J.R.R. Tolkien",
                                genero = "Fantasía",
                                leido = false,
                            ),
                            Libro(
                                titulo = "Neuromante",
                                autor = "William Gibson",
                                genero = "Aventura",
                                leido = true,
                            ),
                        ),
                    ),
                    Persona(
                        id = 3,
                        nombre = "Sofía",
                        libros = mutableListOf(
                            Libro(
                                titulo = "Dune",
                                autor = "Frank Herbert",
                                genero = "Ciencia ficción",
                                leido = false,
                            ),
                            Libro(
                                titulo = "El libro del desasosiego",
                                autor = "Fernando Pessoa",
                                genero = "Lírica",
                                leido = true,
                            ),
                            Libro(
                                titulo = "Fundacion",
                                autor = "Isaac Asimov",
                                genero = "Aventura",
                                leido = true,
                            ),
                            Libro(
                                titulo = "El Hobbit",
                                autor = "J.R.R. Tolkien",
                                genero = "Fantasía",
                                leido = false,
                            ),
                            Libro(
                                titulo = "Neuromante",
                                autor = "William Gibson",
                                genero = "Aventura",
                                leido = true,
                            ),
                        )
                    ),
                    Persona(
                        id = 4,
                        nombre = "Daniel",
                        libros = mutableListOf(
                            Libro(
                                titulo = "Dune",
                                autor = "Frank Herbert",
                                genero = "Ciencia ficción",
                                leido = false,
                            ),
                            Libro(
                                titulo = "El libro del desasosiego",
                                autor = "Fernando Pessoa",
                                genero = "Lírica",
                                leido = true,
                            ),
                            Libro(
                                titulo = "Fundacion",
                                autor = "Isaac Asimov",
                                genero = "Aventura",
                                leido = true,
                            ),
                            Libro(
                                titulo = "El Hobbit",
                                autor = "J.R.R. Tolkien",
                                genero = "Fantasía",
                                leido = false,
                            ),
                            Libro(
                                titulo = "Neuromante",
                                autor = "William Gibson",
                                genero = "Aventura",
                                leido = true,
                            ),
                        )
                    ),
                    Persona(
                        id = 5,
                        nombre = "Elena",
                        libros = mutableListOf(
                            Libro(
                                titulo = "Dune",
                                autor = "Frank Herbert",
                                genero = "Ciencia ficción",
                                leido = false,
                            ),
                            Libro(
                                titulo = "El libro del desasosiego",
                                autor = "Fernando Pessoa",
                                genero = "Lírica",
                                leido = true,
                            ),
                            Libro(
                                titulo = "Fundacion",
                                autor = "Isaac Asimov",
                                genero = "Aventura",
                                leido = true,
                            ),
                            Libro(
                                titulo = "El Hobbit",
                                autor = "J.R.R. Tolkien",
                                genero = "Fantasía",
                                leido = false,
                            ),
                            Libro(
                                titulo = "Neuromante",
                                autor = "William Gibson",
                                genero = "Aventura",
                                leido = true,
                            ),
                        ),
                    ),
                ),
                personaSeleccionada = Persona(
                    id = 1,
                    nombre = "Lucía",
                    libros = mutableListOf(
                        Libro(
                            titulo = "El nombre del viento",
                            autor = "Patrick Rothfuss",
                            genero = "Fantasía",
                            leido = true,
                        ),
                        Libro(
                            titulo = "Dune",
                            autor = "Frank Herbert",
                            genero = "Ciencia ficción",
                            leido = false,
                        ),
                        Libro(
                            titulo = "Fundacion",
                            autor = "Isaac Asimov",
                            genero = "Aventura",
                            leido = true,
                        ),
                        Libro(
                            titulo = "El Hobbit",
                            autor = "J.R.R. Tolkien",
                            genero = "Fantasía",
                            leido = false,
                        ),
                        Libro(
                            titulo = "Neuromante",
                            autor = "William Gibson",
                            genero = "Aventura",
                            leido = true,
                        ),
                    ),
                ),
                libroSeleccionado = Libro(
                    titulo = "El nombre del viento",
                    autor = "Patrick Rothfuss",
                    genero = "Fantasía",
                    leido = true,
                ),
            ),
            snackbarHostState = SnackbarHostState(),
            onDeletePersona = { },
            onSelectPersona = { },
            onDeleteLibro = {},
            onSelectLibro = {},
            onAddLibro = {},
            onChangeLibro = {},
            onChangeLeido = {} as (Libro, Boolean) -> Unit,
        )
    }
}