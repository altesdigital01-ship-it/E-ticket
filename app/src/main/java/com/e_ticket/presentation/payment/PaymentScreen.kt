package com.e_ticket.presentation.payment

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.*
import androidx.compose.runtime.*

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.e_ticket.presentation.navigation.Screen

import com.e_ticket.ui.theme.OrangePayment
import com.e_ticket.ui.theme.BlueInfo
import androidx.compose.material.icons.filled.Smartphone
import androidx.compose.material.icons.filled.Payment

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PaymentScreen(navController: NavHostController) {
    var showPhoneDialog by remember { mutableStateOf(false) }
    var selectedProvider by remember { mutableStateOf("") }
    var phoneNumber by remember { mutableStateOf("") }

    if (showPhoneDialog) {
        AlertDialog(
            onDismissRequest = { showPhoneDialog = false },
            confirmButton = {
                Button(
                    onClick = {
                        showPhoneDialog = false
                        navController.navigate("payment_processing")
                    },
                    enabled = phoneNumber.length >= 8
                ) {
                    Text("Confirmer")
                }
            },
            dismissButton = {
                TextButton(onClick = { showPhoneDialog = false }) {
                    Text("Annuler")
                }
            },
            title = { Text("Paiement $selectedProvider") },
            text = {
                Column {
                    Text("Entrez votre numéro de téléphone pour valider le paiement.", fontSize = 14.sp)
                    Spacer(modifier = Modifier.height(16.dp))
                    OutlinedTextField(
                        value = phoneNumber,
                        onValueChange = { if (it.length <= 8) phoneNumber = it },
                        label = { Text("Numéro de téléphone") },
                        prefix = { Text("+226 ") },
                        keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(
                            keyboardType = androidx.compose.ui.text.input.KeyboardType.Phone
                        ),
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                }
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Moyen de paiement", fontSize = 16.sp, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp)
        ) {
            PaymentOptionItem("Orange Money", OrangePayment, Icons.Default.Smartphone, onClick = {
                selectedProvider = "Orange Money"
                showPhoneDialog = true
            })
            Spacer(modifier = Modifier.height(16.dp))
            PaymentOptionItem("Moov Money", BlueInfo, Icons.Default.Smartphone, onClick = {
                selectedProvider = "Moov Money"
                showPhoneDialog = true
            })
            Spacer(modifier = Modifier.height(16.dp))
            PaymentOptionItem("Carte bancaire", Color(0xFF424242), Icons.Default.Payment, onClick = { navController.navigate("payment_processing") })

            Spacer(modifier = Modifier.weight(1f))

            TextButton(
                onClick = { navController.popBackStack() },
                modifier = Modifier.align(Alignment.CenterHorizontally)
            ) {
                Text("Annuler", color = Color.Gray)
            }
        }
    }
}


@Composable
fun PaymentOptionItem(name: String, color: Color, icon: androidx.compose.ui.graphics.vector.ImageVector, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(72.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5))
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(color, RoundedCornerShape(8.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(icon, contentDescription = null, tint = Color.White, modifier = Modifier.size(24.dp))
                }
                Spacer(modifier = Modifier.width(16.dp))
                Text(name, fontWeight = FontWeight.Medium, fontSize = 16.sp)
            }
            Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = Color.Gray)
        }
    }
}
