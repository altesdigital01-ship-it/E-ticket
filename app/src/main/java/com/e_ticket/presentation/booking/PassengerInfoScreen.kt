package com.e_ticket.presentation.booking

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.e_ticket.presentation.booking.viewmodel.BookingViewModel
import com.e_ticket.presentation.navigation.Screen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PassengerInfoScreen(
    navController: NavHostController,
    viewModel: BookingViewModel = hiltViewModel()
) {
    val passengerName by viewModel.passengerName.collectAsState()
    val passengerPhone by viewModel.passengerPhone.collectAsState()
    var idType by remember { mutableStateOf("Carte Nationale d'Identité") }
    var idNumber by remember { mutableStateOf("123456789A") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Informations passager", fontSize = 16.sp, fontWeight = FontWeight.Bold) },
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
                .verticalScroll(rememberScrollState())
        ) {
            Text("Passager 1", fontWeight = FontWeight.Bold, fontSize = 14.sp)
            
            Spacer(modifier = Modifier.height(20.dp))

            InputField(label = "Nom complet", value = passengerName, onValueChange = { viewModel.updatePassengerInfo(it, passengerPhone) })
            Spacer(modifier = Modifier.height(20.dp))
            InputField(label = "Téléphone", value = passengerPhone, onValueChange = { viewModel.updatePassengerInfo(passengerName, it) })
            Spacer(modifier = Modifier.height(20.dp))
            InputField(label = "Pièce d'identité", value = idType, onValueChange = { idType = it })
            Spacer(modifier = Modifier.height(20.dp))
            InputField(label = "Numéro pièce d'identité", value = idNumber, onValueChange = { idNumber = it })

            Spacer(modifier = Modifier.weight(1f))
            Spacer(modifier = Modifier.height(40.dp))

            Button(
                onClick = { navController.navigate(Screen.BookingSummary.route) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0E693D)),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("Continuer", fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun InputField(label: String, value: String, onValueChange: (String) -> Unit) {
    Column {
        Text(label, fontSize = 12.sp, color = Color.Gray)
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(8.dp),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedContainerColor = Color.Transparent,
                focusedContainerColor = Color.Transparent,
                unfocusedBorderColor = Color(0xFFE0E0E0),
                focusedBorderColor = Color(0xFF0E693D)
            )
        )
    }
}
