package com.e_ticket.presentation.ticket

import android.graphics.Bitmap
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.google.zxing.BarcodeFormat
import com.google.zxing.qrcode.QRCodeWriter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TicketDetailsScreen(navController: NavHostController) {
    val reservationNumber = "ETBF2405250001"
    val qrCodeBitmap = remember { generateQRCode(reservationNumber) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mon ticket", fontSize = 16.sp, fontWeight = FontWeight.Bold) },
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
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0xFF0E693D))
                            .padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("E-TICKET BF", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                    }
                    
                    Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Ouagadougou → Bobo-Dioulasso", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        
                        Spacer(modifier = Modifier.height(24.dp))
                        
                        // QR Code réel
                        if (qrCodeBitmap != null) {
                            Image(
                                bitmap = qrCodeBitmap.asImageBitmap(),
                                contentDescription = "QR Code Réservation",
                                modifier = Modifier.size(180.dp)
                            )
                        } else {
                            Box(
                                modifier = Modifier
                                    .size(180.dp)
                                    .background(Color(0xFFF5F5F5), RoundedCornerShape(8.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("Erreur QR Code", color = Color.Gray)
                            }
                        }
                        
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(reservationNumber, fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = Color.Gray)
                        
                        Spacer(modifier = Modifier.height(32.dp))
                        
                        TicketInfoRow("Passager", "Ibrahim Ouédraogo")
                        TicketInfoRow("Date", "25 Mai 2024")
                        TicketInfoRow("Heure", "07:00")
                        TicketInfoRow("Siège", "2B")
                        TicketInfoRow("Compagnie", "Sahara Transport")
                        
                        HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp), color = Color(0xFFF5F5F5))
                        
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Total payé", color = Color.Gray, fontSize = 14.sp)
                            Text("5 500 FCFA", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF0E693D))
                        }
                    }
                }
            }
        }
    }
}

private fun generateQRCode(content: String): Bitmap? {
    return try {
        val writer = QRCodeWriter()
        val bitMatrix = writer.encode(content, BarcodeFormat.QR_CODE, 512, 512)
        val width = bitMatrix.width
        val height = bitMatrix.height
        val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.RGB_565)
        for (x in 0 until width) {
            for (y in 0 until height) {
                bitmap.setPixel(x, y, if (bitMatrix.get(x, y)) android.graphics.Color.BLACK else android.graphics.Color.WHITE)
            }
        }
        bitmap
    } catch (e: Exception) {
        null
    }
}

@Composable
fun TicketInfoRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, color = Color.Gray, fontSize = 12.sp)
        Text(value, fontWeight = FontWeight.Medium, fontSize = 12.sp)
    }
}
