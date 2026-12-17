package com.example.testrest.ui.common

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.testrest.R
import com.example.testrest.domain.model.Cosa
import com.example.testrest.ui.theme.primaryDark

@Composable
fun RecyclerCosas(
    cosas : List<Cosa>,
    cosaSeleccionada: Cosa?,
    onSelectCosa: (Cosa) -> Unit,

    ) {
        Row(){
            Icon(
                painter = painterResource(id = R.drawable.baseline_school_24),
                contentDescription = "GestionAlumnosIcon",
                modifier = Modifier.size(20.dp).weight(0.15F),
                tint = primaryDark,
            )
            Text(
                modifier = Modifier.weight(0.85F),
                text = "Lista de cosas",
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
                items = cosas,
                key = { cosa -> cosa.id }
            ) { cosa ->

                ItemCosa(
                    cosa = cosa,
                    isSelected = cosa.id == cosaSeleccionada?.id,
                    onSelectCosa = onSelectCosa,
                )
            }
        }

}