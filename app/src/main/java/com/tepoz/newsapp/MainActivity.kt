package com.tepoz.newsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tepoz.newsapp.ui.theme.NewsAppTheme

data class Noticia(
    val titulo: String,
    val fecha: String
)
data class NoticiaMundo(
    val titulo: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NewsAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    HomeScreen(
                        innerPadding
                    )
                }
            }
        }
    }
}

@Composable
fun HomeScreen(innerPadding: PaddingValues) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(10.dp)
            .padding(innerPadding)
    ) {
        // 🔎 TopBar con buscador
        OutlinedTextField(
            value = "",
            onValueChange = {},
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Buscar"
                )
            },
            placeholder = {
                Text(text = "Buscar", fontWeight = FontWeight.Bold)
            },
            singleLine = true,
            shape = RoundedCornerShape(25.dp)
        )

        // 🟪 Tabs
        var selectedTabIndex by remember { mutableStateOf(0) }
        val tabs = listOf("Noticias", "Eventos", "Clima")

        TabRow(
            selectedTabIndex = selectedTabIndex,
            modifier = Modifier.fillMaxWidth(),
            containerColor = Color.White
        ) {
            tabs.forEachIndexed { index, title ->
                val isEnabled = index == 0 // Solo Noticias habilitado
                Tab(
                    selected = selectedTabIndex == index,
                    onClick = { if (isEnabled) selectedTabIndex = index },
                    enabled = isEnabled,
                    text = {
                        Text(
                            text = title,
                            fontSize = 18.sp,
                            fontWeight = if (selectedTabIndex == index) FontWeight.Bold else FontWeight.Normal,
                            color = if (isEnabled) Color.Black else Color.LightGray
                        )
                    }
                )
            }
        }

        // 📌 Contenido principal (scroll)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            // Últimas noticias
            Text(
                text = "Últimas noticias",
                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold)
            )
            Spacer(modifier = Modifier.height(16.dp))

            val noticias = listOf(
                Noticia("El presidente de EE.UU. no muestra signos de arrepentimiento...", "febrero 08 - 2024"),
                Noticia("Baños públicos de CDMX serán renovados", "febrero 10 - 2024"),
                Noticia("Clima extremo en el norte del país", "febrero 12 - 2024")
            )

            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                items(noticias) { noticia ->
                    NoticiaCard(noticia)
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Alrededor del mundo
            Text(
                text = "Alrededor del mundo",
                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold)
            )
            Spacer(modifier = Modifier.height(16.dp))

            val noticiasMundo = listOf(
                NoticiaMundo("El presidente de EE.UU. no muestra signos de arrepentimiento..."),
                NoticiaMundo("Bañarse en la piscina del desierto de Cleopatra"),
                NoticiaMundo("Gigantes tecnológicos"),
                NoticiaMundo("El rover de Marte envía")
            )

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.height(500.dp) // altura fija para que no choque con el scroll
            ) {
                items(noticiasMundo) { noticia ->
                    NoticiaMundoCard(noticia)
                }
            }
        }
    }
}

@Composable
fun NoticiaCard(noticia: Noticia) {
    Surface(
        modifier = Modifier
            .width(250.dp)
            .height(180.dp),
        color = Color(0xFF6C63FF),
        shape = RoundedCornerShape(24.dp),
        shadowElevation = 4.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = noticia.titulo,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
            Text(
                text = noticia.fecha,
                color = Color.White,
                fontSize = 12.sp
            )
        }
    }
}

@Composable
fun NoticiaMundoCard(noticia: NoticiaMundo) {
    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp))
            .background(Color.LightGray) // espacio reservado
            .height(180.dp)
            .fillMaxWidth(),
        verticalArrangement = Arrangement.Bottom,
        horizontalAlignment = Alignment.Start
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFE0E0E0))
                .padding(12.dp)
        ) {
            Text(
                text = noticia.titulo,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = Color.Black
            )
        }
    }
}


@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun GreetingPreview() {
    NewsAppTheme {
        HomeScreen(
            innerPadding = PaddingValues(0.dp)
        )
    }
}