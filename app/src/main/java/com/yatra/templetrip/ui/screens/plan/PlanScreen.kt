package com.yatra.templetrip.ui.screens.plan

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlanScreen(navController: NavController) {
    // TODO: Integrate with plan store
    val planItems = remember { mutableStateListOf<String>() }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Your Plan", fontWeight = FontWeight.Bold) },
                actions = {
                    if (planItems.isNotEmpty()) {
                        IconButton(onClick = { /* TODO: Clear plan */ }) {
                            Icon(Icons.Default.DeleteSweep, contentDescription = "Clear")
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    actionIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        floatingActionButton = {
            if (planItems.isNotEmpty()) {
                ExtendedFloatingActionButton(
                    onClick = { /* TODO: Save plan */ },
                    icon = { Icon(Icons.Default.Save, contentDescription = null) },
                    text = { Text("Save Plan") }
                )
            }
        }
    ) { paddingValues ->
        if (planItems.isEmpty()) {
            // Empty State
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Map,
                    contentDescription = null,
                    modifier = Modifier.size(100.dp),
                    tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)
                )
                
                Spacer(modifier = Modifier.height(24.dp))
                
                Text(
                    text = "No temples in your plan",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Text(
                    text = "Start adding temples from the home screen to create your yatra itinerary",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 32.dp)
                )
                
                Spacer(modifier = Modifier.height(24.dp))
                
                Button(onClick = { navController.popBackStack() }) {
                    Icon(Icons.Default.TempleHindu, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Browse Temples")
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    // Trip Name Input
                    OutlinedTextField(
                        value = "",
                        onValueChange = { },
                        label = { Text("Trip Name") },
                        placeholder = { Text("My Temple Trip") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                }
                
                item {
                    // Date Picker
                    OutlinedTextField(
                        value = "",
                        onValueChange = { },
                        label = { Text("Trip Date") },
                        placeholder = { Text("Select date") },
                        modifier = Modifier.fillMaxWidth(),
                        readOnly = true,
                        trailingIcon = {
                            Icon(Icons.Default.CalendarToday, contentDescription = null)
                        }
                    )
                }
                
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Temples",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        TextButton(onClick = { /* TODO: Optimize by crowd */ }) {
                            Icon(Icons.Default.AutoAwesome, contentDescription = null, Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Optimize")
                        }
                    }
                }
                
                items(planItems) { item ->
                    // Temple item card - will be replaced with actual temple data
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Text(item, modifier = Modifier.padding(16.dp))
                    }
                }
            }
        }
    }
}
