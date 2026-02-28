package com.example.primerparcial_20804

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview(showBackground = true)
@Composable
fun Console() {

    var isPoweredOn by remember { mutableStateOf(false) }
    var selectedChar by remember { mutableStateOf("") }
    var isConfirmed by remember { mutableStateOf(false) }
    var inputText by remember { mutableStateOf("") }

    val IndigoColor = Color(0xFF2DB1CD)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp)
            .background(color = IndigoColor)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                IconButton(onClick = {
                    isPoweredOn = isPoweredOn
                    selectedChar = ""
                    isConfirmed = false
                    inputText = ""
                }) {
                    Icon(
                        painter = painterResource(id = R.drawable.power),
                        contentDescription = "Encender/Apagar",
                        tint = Color.White
                    )
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(8.dp)
                    .background(Color.Black)
            ) {
                if (isPoweredOn) {
                    if (inputText.lowercase() == "akuma") {
                        Image(
                            painter = painterResource(id = R.drawable.img2),
                            contentDescription = "Akuma",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.FillBounds
                        )
                    } else if (isConfirmed && selectedChar != "") {
                        val imgRes = when (selectedChar) {
                            "mii" -> R.drawable.img5
                            "sonic" -> R.drawable.img4
                            "byleth" -> R.drawable.img1
                            "sergio" -> R.drawable.img3
                            else -> R.drawable.img5
                        }
                        Image(
                            painter = painterResource(id = imgRes),
                            contentDescription = "Confirmado",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.FillBounds
                        )
                    } else {
                        Box(modifier = Modifier.fillMaxSize()) {
                            Image(
                                painter = painterResource(id = R.drawable.img5),
                                contentDescription = "Mii",
                                modifier = Modifier
                                    .size(120.dp, 125.dp)
                                    .align(Alignment.TopCenter)
                                    .border(
                                        2.dp,
                                        if (selectedChar == "mii") Color.Yellow else Color.Gray
                                    ),
                                contentScale = ContentScale.FillBounds
                            )
                            Image(
                                painter = painterResource(id = R.drawable.img4),
                                contentDescription = "Sonic",
                                modifier = Modifier
                                    .size(120.dp, 125.dp)
                                    .align(Alignment.BottomCenter)
                                    .border(
                                        2.dp,
                                        if (selectedChar == "sonic") Color.Yellow else Color.Gray
                                    ),
                                contentScale = ContentScale.FillBounds
                            )
                            Image(
                                painter = painterResource(id = R.drawable.img1),
                                contentDescription = "Byleth",
                                modifier = Modifier
                                    .size(120.dp, 125.dp)
                                    .align(Alignment.CenterStart)
                                    .border(
                                        2.dp,
                                        if (selectedChar == "byleth") Color.Yellow else Color.Gray
                                    ),
                                contentScale = ContentScale.FillBounds
                            )
                            Image(
                                painter = painterResource(id = R.drawable.img3),
                                contentDescription = "Sergio",
                                modifier = Modifier
                                    .size(120.dp, 125.dp)
                                    .align(Alignment.CenterEnd)
                                    .border(
                                        2.dp,
                                        if (selectedChar == "sergio") Color.Yellow else Color.Gray
                                    ),
                                contentScale = ContentScale.FillBounds
                            )
                        }
                    } } }

            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if (isPoweredOn) {
                    val textoMostrar = if (inputText.lowercase() == "Akuma") {
                        "Desbloqueaste a Akuma"
                    } else if (isConfirmed) {
                        val nombre = when (selectedChar) {
                            "mii" -> "Mii fem"
                            "sonic" -> "Sonic"
                            "byleth" -> "Byle "
                            "sergio" -> "Sergio Canals"
                            else -> ""
                        }
                        "Seleccionaste a $nombre"
                    } else {
                        "Selecciona un personaje"
                    }

                    Text(
                        text = textoMostrar,
                        color = Color.Yellow,
                        fontSize = 18.sp,
                        modifier = Modifier.padding(top = 8.dp, bottom = 8.dp)
                    )

                    TextField(
                        value = inputText,
                        onValueChange = { inputText = it }
                    )
                } else {
                    Spacer(modifier = Modifier.height(70.dp))
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(horizontal = 16.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .align(Alignment.CenterStart)
                ) {
                    IconButton(
                        onClick = { if (isPoweredOn && !isConfirmed && inputText.lowercase() != "akuma") selectedChar = "mii" },
                        modifier = Modifier.align(Alignment.TopCenter).size(32.dp)
                    ) {
                        Icon(painter = painterResource(id = R.drawable.up_arrow), contentDescription = "Arriba")
                    }
                    IconButton(
                        onClick = { if (isPoweredOn && !isConfirmed && inputText.lowercase() != "akuma") selectedChar = "sonic" },
                        modifier = Modifier.align(Alignment.BottomCenter).size(32.dp)
                    ) {
                        Icon(painter = painterResource(id = R.drawable.down_arrow), contentDescription = "Abajo")
                    }
                    IconButton(
                        onClick = { if (isPoweredOn && !isConfirmed && inputText.lowercase() != "akuma") selectedChar = "byleth" },
                        modifier = Modifier.align(Alignment.CenterStart).size(32.dp)
                    ) {
                        Icon(painter = painterResource(id = R.drawable.left_arrow), contentDescription = "Izquierda")
                    }
                    IconButton(
                        onClick = { if (isPoweredOn && !isConfirmed && inputText.lowercase() != "akuma") selectedChar = "sergio" },
                        modifier = Modifier.align(Alignment.CenterEnd).size(32.dp)
                    ) {
                        Icon(painter = painterResource(id = R.drawable.right_arrow), contentDescription = "Derecha")
                    }
                }

                Box(
                    modifier = Modifier
                        .size(90.dp)
                        .align(Alignment.CenterEnd)
                        .padding(end = 16.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .align(Alignment.BottomStart)
                            .background(Color.Blue, CircleShape)
                            .clickable {
                                if (isPoweredOn && inputText.lowercase() != "akuma") {
                                    selectedChar = ""
                                    isConfirmed = false
                                }
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Text("B", color = Color.White)
                    }

                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .align(Alignment.TopEnd)
                            .background(Color.Blue, CircleShape)
                            .clickable {
                                if (isPoweredOn && selectedChar != "" && inputText.lowercase() != "akuma") {
                                    isConfirmed = true
                                }
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Text("A", color = Color.White)
                    }
                }
            }

            Text(
                text = "Nintendo ISDN 5Ds",
                color = Color.White,
                fontSize = 18.sp,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(bottom = 8.dp)
            )
        }
    }
}