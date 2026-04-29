package com.e_ticket.presentation.booking

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.e_ticket.presentation.booking.viewmodel.BookingViewModel
import com.e_ticket.presentation.navigation.Screen

import com.e_ticket.ui.theme.GreenDark
import com.e_ticket.ui.theme.OrangePrimary
import androidx.compose.material.icons.filled.Chair
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.spring

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SeatSelectionScreen(
    navController: NavHostController,
    viewModel: BookingViewModel = hiltViewModel()
) {
    val selectedSeats by viewModel.selectedSeats.collectAsState()
    val reservedSeats = setOf("1B", "3C", "4A", "6D", "8B") // Mock data mis à jour

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                        Text("Choix des sièges", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        Text("Ouagadougou → Bobo-Dioulasso", fontSize = 12.sp, color = Color.Gray)
                    }
                },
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
                .padding(16.dp)
        ) {
            // Bus Layout Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Chair, contentDescription = null, tint = GreenDark, modifier = Modifier.size(24.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Avant du Bus", fontWeight = FontWeight.Bold, color = GreenDark)
            }
            
            Spacer(modifier = Modifier.height(20.dp))

            // Legend
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                LegendItem("Libre", Color(0xFFF5F5F5), Color(0xFFE0E0E0))
                LegendItem("Occupé", Color(0xFFE0E0E0), Color.Transparent)
                LegendItem("Choisi", GreenDark, Color.Transparent)
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Seat Grid
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(4),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.width(300.dp)
                ) {
                    val seats = (1..10).flatMap { row -> listOf("A", "B", "C", "D").map { col -> "$row$col" } }
                    items(seats.size) { index ->
                        val seatId = seats[index]
                        
                        // Allée centrale (entre B et C)
                        if (index % 4 == 2 && index != 0) {
                             // Espace pour l'allée (on peut gérer ça autrement mais ici on simplifie)
                        }

                        val isReserved = reservedSeats.contains(seatId)
                        val isSelected = selectedSeats.contains(seatId)
                        
                        SeatItem(
                            id = seatId,
                            isSelected = isSelected,
                            isReserved = isReserved,
                            onClick = {
                                if (!isReserved) {
                                    viewModel.toggleSeatSelection(seatId)
                                }
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Footer info
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("${selectedSeats.size} Siège(s) sélectionné(s)", fontSize = 12.sp, color = Color.Gray)
                        Text(if (selectedSeats.isEmpty()) "Aucun" else selectedSeats.joinToString(", "), fontWeight = FontWeight.Bold, fontSize = 16.sp, color = GreenDark)
                    }
                    Text("${selectedSeats.size * 6000} FCFA", fontWeight = FontWeight.ExtraBold, fontSize = 20.sp, color = OrangePrimary)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { navController.navigate("passenger_info") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = OrangePrimary),
                shape = RoundedCornerShape(8.dp),
                enabled = selectedSeats.isNotEmpty()
            ) {
                Text("Confirmer la sélection", fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun LegendItem(label: String, color: Color, borderColor: Color) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(20.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(color)
                .border(1.dp, borderColor, RoundedCornerShape(4.dp))
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(label, fontSize = 12.sp, color = Color.Gray)
    }
}

@Composable
fun SeatItem(id: String, isSelected: Boolean, isReserved: Boolean, onClick: () -> Unit) {
    val backgroundColor by animateColorAsState(
        targetValue = when {
            isReserved -> Color(0xFFE0E0E0)
            isSelected -> GreenDark
            else -> Color(0xFFF5F5F5)
        },
        animationSpec = spring(), label = "color"
    )
    val contentColor = if (isSelected) Color.White else if (isReserved) Color.Gray else Color.Black
    val borderColor = if (isSelected) GreenDark else Color(0xFFE0E0E0)

    Box(
        modifier = Modifier
            .size(50.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(backgroundColor)
            .border(1.5.dp, borderColor, RoundedCornerShape(10.dp))
            .clickable(enabled = !isReserved) { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(
                Icons.Default.Chair,
                contentDescription = null,
                modifier = Modifier.size(18.dp),
                tint = contentColor.copy(alpha = 0.7f)
            )
            Text(id, color = contentColor, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        }
    }
}
