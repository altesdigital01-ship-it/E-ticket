package com.e_ticket.presentation.payment

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.e_ticket.presentation.navigation.Screen
import kotlinx.coroutines.delay

@Composable
fun PaymentProcessingScreen(navController: NavHostController) {
    var progress by remember { mutableFloatStateOf(0f) }
    
    LaunchedEffect(Unit) {
        while (progress < 1f) {
            delay(1000)
            progress += 0.34f
        }
        navController.navigate("payment_success") {
            popUpTo(Screen.Payment.route) { inclusive = true }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            "Paiement en cours",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            "Veuillez patienter pendant que nous traitons votre paiement.",
            textAlign = TextAlign.Center,
            color = Color.Gray,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(60.dp))

        // Orange Money Logo Placeholder
        Box(
            modifier = Modifier
                .size(100.dp)
                .background(Color(0xFFFF6600), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text("OM", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 24.sp)
        }

        Spacer(modifier = Modifier.height(40.dp))

        Text("Montant", color = Color.Gray, fontSize = 14.sp)
        Text("5 500 FCFA", fontWeight = FontWeight.Bold, fontSize = 24.sp)

        Spacer(modifier = Modifier.height(60.dp))

        // Progress Steps
        ProcessingStep("Connexion au service", progress > 0.3f)
        ProcessingStep("Vérification des informations", progress > 0.6f)
        ProcessingStep("Paiement en cours", progress > 0.9f)
    }
}

@Composable
fun ProcessingStep(text: String, isDone: Boolean) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(24.dp)
                .clip(CircleShape)
                .background(if (isDone) Color(0xFF0E693D) else Color(0xFFF5F5F5)),
            contentAlignment = Alignment.Center
        ) {
            if (isDone) {
                Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
            }
        }
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text,
            color = if (isDone) Color.Black else Color.Gray,
            fontSize = 14.sp,
            fontWeight = if (isDone) FontWeight.Medium else FontWeight.Normal
        )
    }
}
