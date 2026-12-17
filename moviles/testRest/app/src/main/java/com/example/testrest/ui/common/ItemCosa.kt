package com.example.testrest.ui.common

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.testrest.R
import com.example.testrest.domain.model.Cosa
import com.example.testrest.domain.model.examenModels.Libro
import com.example.testrest.ui.theme.errorLight
import com.example.testrest.ui.theme.onPrimaryDark
import com.example.testrest.ui.theme.onPrimaryLight
import com.example.testrest.ui.theme.onSecondaryDark
import com.example.testrest.ui.theme.primaryDark
import com.example.testrest.ui.theme.primaryLight
import com.example.testrest.ui.theme.secondaryDark
import com.example.testrest.ui.theme.secondaryLight


@Composable
fun ItemCosa(
    cosa: Cosa,
    isSelected: Boolean,
    onSelectCosa: (Cosa) -> Unit,

    ) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onSelectCosa(cosa)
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
                        text = cosa.nombre,
                        fontWeight = FontWeight.Bold,
                    )
                    Text(
                        cosa.descripcion,
                        )
                }
                Column(modifier = Modifier
                    .fillMaxSize()
                    .weight(0.25F)) {
                    if (isSelected) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                painter = painterResource(id = R.drawable.baseline_school_24),
                                contentDescription = "GestionAlumnosIcon",
                                modifier = Modifier.weight(0.4F),
                                tint = Color.White,
                            )
                            Text(
                                modifier = Modifier.weight(0.6F),
                                text = cosa.id.toString(),
                            )
                        }

                    }

                }

            }

        }
    }
}