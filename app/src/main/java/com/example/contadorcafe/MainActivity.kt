package com.example.cafecounter

import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import android.os.Bundle

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // ✅ Aquí se lanza la pantalla principal
            CafeCounterScreen()
        }
    }
}

// ─────────────────────────────────────────────
// STATEFUL — dueño del estado (padre)
// ─────────────────────────────────────────────
@Composable
fun CafeCounterScreen() {
    var contador by remember { mutableStateOf(0) }

    CafeCounterContent(
        contador      = contador,
        onAnyadirTaza = { contador++ },
        onReiniciar   = { contador = 0 }
    )
}

// ─────────────────────────────────────────────
// STATELESS — solo muestra datos (hijo)
// ─────────────────────────────────────────────
@Composable
fun CafeCounterContent(
    contador: Int,
    onAnyadirTaza: () -> Unit,
    onReiniciar: () -> Unit
) {
    val hayAdvertencia = contador >= 10
    val colorContador  = if (hayAdvertencia) Color(0xFFD32F2F) else Color(0xFF4E342E)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        // Título
        Text(
            text       = "☕ Contador de Café",
            fontSize   = 26.sp,
            fontWeight = FontWeight.Bold,
            color      = Color(0xFF4E342E)
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Número grande
        Text(
            text       = "$contador",
            fontSize   = 96.sp,
            fontWeight = FontWeight.ExtraBold,
            color      = colorContador
        )

        Text(
            text  = if (contador == 1) "taza" else "tazas",
            fontSize = 18.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Advertencia animada — aparece al llegar a 10
        AnimatedVisibility(
            visible = hayAdvertencia,
            enter   = fadeIn() + scaleIn(),
            exit    = fadeOut()
        ) {
            Card(
                colors   = CardDefaults.cardColors(containerColor = Color(0xFFFFEBEE)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text       = "⚠️ ¡Demasiada cafeína!\nConsidera tomar agua 💧",
                    color      = Color(0xFFD32F2F),
                    fontWeight = FontWeight.SemiBold,
                    fontSize   = 16.sp,
                    textAlign  = TextAlign.Center,
                    modifier   = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Botón: Añadir taza
        Button(
            onClick  = onAnyadirTaza,      // ✅ llama al lambda del padre
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            colors   = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF6D4C41)
            )
        ) {
            Text(text = "+ Añadir taza", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Botón: Reiniciar
        OutlinedButton(
            onClick  = onReiniciar,        // ✅ llama al lambda del padre
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            colors   = ButtonDefaults.outlinedButtonColors(
                contentColor = Color(0xFF6D4C41)
            )
        ) {
            Text(text = "↺ Reiniciar", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }
    }
}

// ─────────────────────────────────────────────
// PREVIEWS
// ─────────────────────────────────────────────
@Preview(showBackground = true, name = "Normal — 3 tazas")
@Composable
fun PreviewNormal() {
    CafeCounterContent(contador = 3, onAnyadirTaza = {}, onReiniciar = {})
}

@Preview(showBackground = true, name = "Advertencia — 10 tazas")
@Composable
fun PreviewAdvertencia() {
    CafeCounterContent(contador = 10, onAnyadirTaza = {}, onReiniciar = {})
}