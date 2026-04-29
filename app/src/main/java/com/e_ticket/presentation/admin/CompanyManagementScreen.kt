package com.e_ticket.presentation.admin

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.e_ticket.domain.model.CompanyStatus
import com.e_ticket.domain.model.TransportCompany
import com.e_ticket.ui.theme.GreenDark
import com.e_ticket.ui.theme.GreenPrimary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CompanyManagementScreen(navController: NavHostController) {
    var showAddDialog by remember { mutableStateOf(false) }
    
    // Realistic seed data for companies
    val companies = remember {
        mutableStateListOf(
            TransportCompany(id = "1", name = "SOGEBAF", sigle = "SOGEBAF", city = "Ouagadougou", status = CompanyStatus.ACTIVE, rating = 4.5f, totalTrips = 1250, isVerified = true),
            TransportCompany(id = "2", name = "TSR (Transport Sana Rasmané)", sigle = "TSR", city = "Ouagadougou", status = CompanyStatus.ACTIVE, rating = 4.8f, totalTrips = 3200, isVerified = true),
            TransportCompany(id = "3", name = "Rakieta Transport", sigle = "RAKIETA", city = "Ouagadougou", status = CompanyStatus.ACTIVE, rating = 4.2f, totalTrips = 850, isVerified = true),
            TransportCompany(id = "4", name = "STMB", sigle = "STMB", city = "Ouagadougou", status = CompanyStatus.ACTIVE, rating = 4.0f, totalTrips = 900, isVerified = true),
            TransportCompany(id = "5", name = "Air Burkina Shuttle", sigle = "AB Shuttle", city = "Ouagadougou", status = CompanyStatus.ACTIVE, rating = 4.6f, totalTrips = 450, isVerified = false),
            TransportCompany(id = "6", name = "Transport Wend Panga", sigle = "WEND PANGA", city = "Ouagadougou", status = CompanyStatus.ACTIVE, rating = 3.9f, totalTrips = 600, isVerified = false)
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Base des sociétés BF", fontSize = 18.sp, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { showAddDialog = true }) {
                        Icon(Icons.Default.Add, contentDescription = "Ajouter")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Color(0xFFF8F9FA))
        ) {
            // Stats Row
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                CompanyStatCard("Total", "${companies.size}", Modifier.weight(1f))
                CompanyStatCard("Vérifiées", "${companies.count { it.isVerified }}", Modifier.weight(1f))
            }

            // Search Bar
            OutlinedTextField(
                value = "",
                onValueChange = {},
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                placeholder = { Text("Rechercher (RCCM, IFU, Nom...)") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors()
            )

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 16.dp),
                verticalArrangement = Arrangement.spacedBy(1.dp) // Subtle divider effect
            ) {
                items(companies) { company ->
                    CompanyItem(company)
                }
            }
        }
    }

    if (showAddDialog) {
        AddCompanyDialog(
            onDismiss = { showAddDialog = false },
            onConfirm = { newCompany ->
                companies.add(newCompany)
                showAddDialog = false
            }
        )
    }
}

@Composable
fun CompanyStatCard(label: String, value: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(label, fontSize = 11.sp, color = Color.Gray)
            Text(value, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = GreenDark)
        }
    }
}

@Composable
fun CompanyItem(company: TransportCompany) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(0.dp), // List style
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column {
            Row(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(52.dp)
                        .background(Color(0xFFF5F5F5), RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(company.sigle.take(2), color = GreenDark, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                }
                
                Spacer(modifier = Modifier.width(16.dp))
                
                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(company.name, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                        if (company.isVerified) {
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(Icons.Default.Verified, contentDescription = "Vérifié", tint = Color(0xFF2196F3), modifier = Modifier.size(16.dp))
                        }
                    }
                    Spacer(modifier = Modifier.height(2.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFFFB300), modifier = Modifier.size(14.dp))
                        Text(" ${company.rating} ", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Text("• ${company.totalTrips} trajets • ${company.city}", color = Color.Gray, fontSize = 12.sp)
                    }
                }
                
                StatusBadge(company.status)
            }
            HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp), color = Color(0xFFF5F5F5))
        }
    }
}


@Composable
fun StatusBadge(status: CompanyStatus) {
    Surface(
        color = if (status == CompanyStatus.ACTIVE) Color(0xFFE8F5E9) else Color(0xFFFFEBEE),
        contentColor = if (status == CompanyStatus.ACTIVE) Color(0xFF2E7D32) else Color(0xFFC62828),
        shape = RoundedCornerShape(16.dp)
    ) {
        Text(
            text = if (status == CompanyStatus.ACTIVE) "Actif" else "Inactif",
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddCompanyDialog(onDismiss: () -> Unit, onConfirm: (TransportCompany) -> Unit) {
    var name by remember { mutableStateOf("") }
    var sigle by remember { mutableStateOf("") }
    var rccm by remember { mutableStateOf("") }
    var ifu by remember { mutableStateOf("") }
    var city by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var isVerified by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Ajouter une société officielle") },
        text = {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                item { OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Nom complet") }, modifier = Modifier.fillMaxWidth()) }
                item { OutlinedTextField(value = sigle, onValueChange = { sigle = it }, label = { Text("Sigle") }, modifier = Modifier.fillMaxWidth()) }
                item { OutlinedTextField(value = rccm, onValueChange = { rccm = it }, label = { Text("RCCM") }, modifier = Modifier.fillMaxWidth()) }
                item { OutlinedTextField(value = ifu, onValueChange = { ifu = it }, label = { Text("IFU") }, modifier = Modifier.fillMaxWidth()) }
                item { OutlinedTextField(value = city, onValueChange = { city = it }, label = { Text("Ville") }, modifier = Modifier.fillMaxWidth()) }
                item { OutlinedTextField(value = phone, onValueChange = { phone = it }, label = { Text("Téléphone") }, modifier = Modifier.fillMaxWidth()) }
                item {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(checked = isVerified, onCheckedChange = { isVerified = it })
                        Text("Société vérifiée")
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    onConfirm(TransportCompany(name = name, sigle = sigle, rccm = rccm, ifu = ifu, city = city, phone = phone, isVerified = isVerified))
                },
                colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary)
            ) {
                Text("Ajouter & Synchroniser")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Annuler")
            }
        }
    )
}
