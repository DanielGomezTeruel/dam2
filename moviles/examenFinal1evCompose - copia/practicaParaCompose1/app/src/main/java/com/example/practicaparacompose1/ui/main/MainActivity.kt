package com.example.practicaparacompose1.ui.main

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.VideogameAsset
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.practicaparacompose1.R
import com.example.practicaparacompose1.domain.model.examenModels.Juego
import com.example.practicaparacompose1.domain.model.examenModels.Login
import com.example.practicaparacompose1.domain.model.examenModels.Usuario
import com.example.practicaparacompose1.ui.common.DeviceConfiguration
import com.example.practicaparacompose1.ui.common.EditHoras
import com.example.practicaparacompose1.ui.common.EditHorasLandscape
import com.example.practicaparacompose1.ui.common.Login
import com.example.practicaparacompose1.ui.common.LoginLandscape
import com.example.practicaparacompose1.ui.common.RecyclerJuegos
import com.example.practicaparacompose1.ui.common.RecyclerUsuarios
import com.example.practicaparacompose1.ui.common.currentDeviceConfiguration
import com.example.practicaparacompose1.ui.theme.AppTheme
import com.example.practicaparacompose1.ui.theme.onPrimaryLight
import com.example.practicaparacompose1.ui.theme.primaryDark
import com.example.practicaparacompose1.ui.theme.primaryLight
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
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
    viewModel: MainViewModel = hiltViewModel(),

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
        onDeleteUsuario = viewModel::handleDeleteUsuario,
        onDeleteJuego = viewModel::handleDeleteJuego,
        onSelectUsuario = viewModel::handleSelectUsuario,
        onSelectJuego = viewModel::handleSelectJuego,
        onChangeJuego = viewModel::handleChangeJuego,
        updateJuego = viewModel::handleUpdateJuego,
        onChangeLogin = viewModel::handleChangeLogin,
        requestLogin = viewModel::handleRequestLogin,
    )

}

@Composable
fun MainPantallaContent(
    state: MainState,
    snackbarHostState: SnackbarHostState,
    onDeleteUsuario: (Usuario) -> Unit,
    onDeleteJuego: (Juego) -> Unit,
    onSelectUsuario: (Usuario) -> Unit,
    onSelectJuego: (Juego) -> Unit,
    onChangeJuego: (Juego?) -> Unit,
    updateJuego: () -> Unit,
    onChangeLogin: (Login) -> Unit,
    requestLogin: () -> Unit,
) {
    when (currentDeviceConfiguration()) {
        DeviceConfiguration.MOBILE_PORTRAIT -> {
            MainPantallaContentMobilePortrait(
                state = state,
                snackbarHostState = snackbarHostState,
                onDeleteUsuario = onDeleteUsuario,
                onDeleteJuego = onDeleteJuego,
                onSelectUsuario = onSelectUsuario,
                onSelectJuego = onSelectJuego,
                onChangeJuego = onChangeJuego,
                updateJuego = updateJuego,
                onChangeLogin = onChangeLogin,
                requestLogin = requestLogin,
            )
        }

        DeviceConfiguration.MOBILE_LANDSCAPE -> {
            MainPantallaContentMobileLandscape(
                state = state,
                snackbarHostState = snackbarHostState,
                onDeleteUsuario = onDeleteUsuario,
                onDeleteJuego = onDeleteJuego,
                onSelectUsuario = onSelectUsuario,
                onSelectJuego = onSelectJuego,
                onChangeJuego = onChangeJuego,
                updateJuego = updateJuego,
                onChangeLogin = onChangeLogin,
                requestLogin = requestLogin,
            )
        }

        DeviceConfiguration.TABLET_PORTRAIT,
        DeviceConfiguration.TABLET_LANDSCAPE,
        DeviceConfiguration.DESKTOP -> {

        }
    }
}

@Composable
fun MainPantallaContentMobilePortrait(
    state: MainState,
    snackbarHostState: SnackbarHostState,
    onDeleteUsuario: (Usuario) -> Unit,
    onDeleteJuego: (Juego) -> Unit,
    onSelectUsuario: (Usuario) -> Unit,
    onSelectJuego: (Juego) -> Unit,
    onChangeJuego: (Juego?) -> Unit,
    updateJuego: () -> Unit,
    onChangeLogin: (Login) -> Unit,
    requestLogin: () -> Unit,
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
                    Icons.Filled.VideogameAsset,
                    contentDescription = "Game",
                    tint = onPrimaryLight,
                    modifier = Modifier.weight(0.25F)
                )
                Text(
                    modifier = Modifier.weight(0.75F),
                    text = "Game Library",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                )
            }
            Column(
                Modifier
                    .fillMaxSize()
                    .weight(0.4F)
            ) {
                Row() {
                    Login(state.login, onChangeLogin, requestLogin)
                }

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
                        text = "Usuarios",
                    )
                }

            }
            Row(
                Modifier
                    .weight(0.4F)
            ) {
                RecyclerUsuarios(
                    usuarios = state.usuarios,
                    usuarioSeleccionado = state.usuarioSeleccionado,
                    onSelectUsuario = onSelectUsuario,
                    onDeleteUsuario = onDeleteUsuario,
                )
            }
            Row(
                modifier = Modifier.weight(0.5F),
            ) {
                Column(modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth()) {
                    RecyclerJuegos(
                        usuarioSeleccionado = state.usuarioSeleccionado,
                        juegoSeleccionado = state.juegoSeleccionado,
                        onSelectJuego = onSelectJuego,
                        onDeleteJuego = onDeleteJuego,
                    )
                }
            }
            //Añadir form
            Row(
                modifier = Modifier.weight(0.3F),
            ) {
                EditHoras(
                    juego = state.juegoSeleccionado,
                    onChangeJuego = onChangeJuego,
                    updateJuego = updateJuego
                )

            }
        }
    }
}

@Composable
fun MainPantallaContentMobileLandscape(
    state: MainState,
    snackbarHostState: SnackbarHostState,
    onDeleteUsuario: (Usuario) -> Unit,
    onDeleteJuego: (Juego) -> Unit,
    onSelectUsuario: (Usuario) -> Unit,
    onSelectJuego: (Juego) -> Unit,
    onChangeJuego: (Juego?) -> Unit,
    updateJuego: () -> Unit,
    onChangeLogin: (Login) -> Unit,
    requestLogin: () -> Unit,
) {

    Scaffold(
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            Row(Modifier.weight(0.2F)) {

                Row(
                    modifier = Modifier
                        .weight(0.25F)
                        .background(primaryLight),
                    verticalAlignment = Alignment.CenterVertically,

                    ) {
                    Icon(
                        Icons.Filled.VideogameAsset,
                        contentDescription = "Game",
                        tint = onPrimaryLight,
                        modifier = Modifier.weight(0.25F)
                    )
                    Text(
                        modifier = Modifier.weight(0.75F),
                        text = "Game Library",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                    )
                }
                Row(Modifier.weight(0.75F)) {
                    LoginLandscape(state.login, onChangeLogin, requestLogin)
                }
            }
            Row(Modifier.weight(0.8F)) {
                Column(
                    Modifier
                        .fillMaxSize()
                        .weight(0.4F)
                ) {

                    Row(
                        modifier = Modifier.weight(0.15F),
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
                            text = "Usuarios",
                        )
                    }


                    Row(
                        Modifier
                            .weight(0.85F)
                    ) {
                        RecyclerUsuarios(
                            usuarios = state.usuarios,
                            usuarioSeleccionado = state.usuarioSeleccionado,
                            onSelectUsuario = onSelectUsuario,
                            onDeleteUsuario = onDeleteUsuario,
                        )
                    }
                }

                Column(modifier = Modifier.weight(0.6F)) {
                    Row(Modifier.weight(0.85F)) {
                        RecyclerJuegos(
                            usuarioSeleccionado = state.usuarioSeleccionado,
                            juegoSeleccionado = state.juegoSeleccionado,
                            onSelectJuego = onSelectJuego,
                            onDeleteJuego = onDeleteJuego,
                        )

                    }
                    Row(
                        modifier = Modifier.weight(0.15F),
                    ) {
                        EditHorasLandscape(
                            juego = state.juegoSeleccionado,
                            onChangeJuego = onChangeJuego,
                            updateJuego = updateJuego
                        )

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
        MainPantallaContentMobilePortrait(
            state = MainState(),
            snackbarHostState = SnackbarHostState(),
            onDeleteUsuario = { },
            onDeleteJuego = { },
            onSelectUsuario = { },
            onSelectJuego = { },
            onChangeJuego = { },
            updateJuego = { },
            onChangeLogin = { },
            requestLogin = { },
        )
    }
}

@Preview(showBackground = true, device = "spec:parent=medium_phone,orientation=landscape")
@Composable
fun MainPantallaPreviewLandscape() {
    AppTheme {
        MainPantallaContentMobileLandscape(
            state = MainState(),
            snackbarHostState = SnackbarHostState(),
            onDeleteUsuario = { },
            onDeleteJuego = { },
            onSelectUsuario = { },
            onSelectJuego = { },
            onChangeJuego = { },
            updateJuego = { },
            onChangeLogin = { },
            requestLogin = { },
        )
    }
}