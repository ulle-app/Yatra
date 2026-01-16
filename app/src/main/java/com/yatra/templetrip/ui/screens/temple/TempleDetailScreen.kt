package com.yatra.templetrip.ui.screens.temple

import com.yatra.templetrip.util.ImageUtils
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.yatra.templetrip.data.model.Temple
import com.yatra.templetrip.data.repository.Result
import com.yatra.templetrip.data.repository.TempleRepository
import com.yatra.templetrip.ui.theme.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class TempleDetailUiState(
    val temple: Temple? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class TempleDetailViewModel @Inject constructor(
    private val templeRepository: TempleRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(TempleDetailUiState())
    val uiState = _uiState.asStateFlow()

    fun getTempleDetails(id: String) {
        viewModelScope.launch {
            _uiState.value = TempleDetailUiState(isLoading = true)
            val result = templeRepository.getTempleDetails(id)
            when (result) {
                is Result.Success -> _uiState.value = TempleDetailUiState(temple = result.data)
                is Result.Error -> _uiState.value = TempleDetailUiState(error = result.message)
                else -> {}
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TempleDetailScreen(
    templeId: String,
    navController: NavController,
    viewModel: TempleDetailViewModel = androidx.hilt.navigation.compose.hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    var selectedTabIndex by remember { mutableIntStateOf(0) }
    val tabs = listOf("Info", "History", "Science", "Spiritual")

    LaunchedEffect(templeId) {
        viewModel.getTempleDetails(templeId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(uiState.temple?.name ?: "Temple Details") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent,
                    titleContentColor = White,
                    navigationIconContentColor = White
                ),
                modifier = Modifier.background(
                    Brush.verticalGradient(
                        colors = listOf(Color.Black.copy(alpha = 0.5f), Color.Transparent)
                    )
                )
            )
        }
    ) { paddingValues ->
        when {
            uiState.isLoading -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = OrangePrimary)
                }
            }
            uiState.error != null -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(text = uiState.error!!, color = Error)
                }
            }
            uiState.temple != null -> {
                val temple = uiState.temple!!
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                ) {
                    // Hero Image
                    Box(modifier = Modifier.height(300.dp)) {
                        AsyncImage(
                            model = ImageUtils.getFullImageUrl(temple.imageUrl),
                            contentDescription = temple.name,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.8f))
                                    )
                                )
                        )
                        Column(
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .padding(16.dp)
                        ) {
                            Text(
                                text = temple.name,
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold,
                                color = White
                            )
                            Text(
                                text = "${temple.location}, ${temple.state}",
                                style = MaterialTheme.typography.bodyLarge,
                                color = White.copy(alpha = 0.8f)
                            )
                            
                            Spacer(modifier = Modifier.height(16.dp))
                            
                            // Quick Stats
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                MiniStat(
                                    icon = Icons.Default.Groups,
                                    label = temple.crowd?.crowdLevel?.uppercase() ?: "MEDIUM",
                                    color = getCrowdColor(temple.crowd?.crowdLevel ?: "medium")
                                )
                                MiniStat(
                                    icon = Icons.Default.AccessTime,
                                    label = temple.crowd?.waitTime ?: "N/A",
                                    color = OrangePrimary
                                )
                            }
                        }
                    }

                    // Tab Row
                    TabRow(
                        selectedTabIndex = selectedTabIndex,
                        containerColor = BackgroundWhite,
                        contentColor = OrangePrimary,
                        indicator = { tabPositions ->
                            TabRowDefaults.SecondaryIndicator(
                                Modifier.tabIndicatorOffset(tabPositions[selectedTabIndex]),
                                color = OrangePrimary
                            )
                        }
                    ) {
                        tabs.forEachIndexed { index, title ->
                            Tab(
                                selected = selectedTabIndex == index,
                                onClick = { selectedTabIndex = index },
                                text = { Text(title, fontWeight = FontWeight.SemiBold) }
                            )
                        }
                    }

                    // Tab Content
                    Column(modifier = Modifier.padding(16.dp)) {
                        when (selectedTabIndex) {
                            0 -> InfoTab(temple)
                            1 -> HistoryTab(temple)
                            2 -> ScienceTab(temple)
                            3 -> SpiritualTab(temple)
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(80.dp)) // Bottom padding
                }
            }
        }
    }
}

@Composable
fun MiniStat(
    icon: ImageVector,
    label: String,
    color: Color
) {
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = Color.White.copy(alpha = 0.2f),
        modifier = Modifier
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(imageVector = icon, contentDescription = null, tint = color, modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.width(4.dp))
            Text(text = label, style = MaterialTheme.typography.labelSmall, color = White, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun InfoTab(temple: Temple) {
    Column(verticalArrangement = Arrangement.spacedBy(24.dp)) {
        // About
        Section(title = "About", icon = Icons.Default.Info) {
            Text(
                text = temple.description ?: "Load information about this temple...",
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary
            )
        }

        // Timings
        Section(title = "Timings", icon = Icons.Default.Schedule) {
            Text(
                text = temple.timings ?: "Timings not available",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium,
                color = TextPrimary
            )
            temple.timingDetails?.forEach { detail ->
                Text(
                    text = "• $detail",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary,
                    modifier = Modifier.padding(top = 4.dp, start = 8.dp)
                )
            }
        }

        // Best Time
        Section(title = "Best Time to Visit", icon = Icons.Default.CalendarToday) {
            Text(
                text = temple.bestTimeToVisit ?: "Information not available",
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary
            )
        }
        
        // Dos & Donts
        if (!temple.dos.isNullOrEmpty() || !temple.donts.isNullOrEmpty()) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                // Dos
                if (!temple.dos.isNullOrEmpty()) {
                   Column(modifier = Modifier.weight(1f)) {
                       Text(text = "Do's", style = MaterialTheme.typography.titleSmall, color = Success, fontWeight = FontWeight.Bold)
                       temple.dos.forEach { 
                           Text(text = "✓ $it", style = MaterialTheme.typography.bodySmall, color = TextSecondary, modifier = Modifier.padding(vertical = 2.dp))
                       }
                   } 
                }
                
                // Donts
                if (!temple.donts.isNullOrEmpty()) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = "Don'ts", style = MaterialTheme.typography.titleSmall, color = Error, fontWeight = FontWeight.Bold)
                        temple.donts.forEach {
                            Text(text = "✗ $it", style = MaterialTheme.typography.bodySmall, color = TextSecondary, modifier = Modifier.padding(vertical = 2.dp))
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun HistoryTab(temple: Temple) {
    Column(verticalArrangement = Arrangement.spacedBy(24.dp)) {
        Section(title = "Historical Origins", icon = Icons.Default.History, tint = Color(0xFFD97706)) {
            Text(
                text = temple.uniqueness?.history ?: "Historical records are being digitized.",
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary
            )
        }
        
        // Timeline visual
        Column(modifier = Modifier.padding(start = 8.dp)) {
            TimelineItem(
                title = "Origins",
                description = "Ancient roots tracing back centuries.",
                isLast = false,
                color = Color.Gray
            )
            TimelineItem(
                title = "Current Structure",
                description = "Renovations and major architectural updates.",
                isLast = true,
                color = OrangePrimary
            )
        }
    }
}

@Composable
fun ScienceTab(temple: Temple) {
    Column(verticalArrangement = Arrangement.spacedBy(24.dp)) {
        Card(
            colors = CardDefaults.cardColors(containerColor = Color(0xFFEEF2FF)), // Indigo-50
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Science, contentDescription = null, tint = Color(0xFF4F46E5))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "Scientific Marvels", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = Color(0xFF312E81))
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = temple.uniqueness?.scientific ?: "Ancient engineering marvels.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF3730A3)
                )
            }
        }

        Section(title = "Key Observations", icon = Icons.Default.Architecture) {
            Surface(shape = RoundedCornerShape(8.dp), border = androidx.compose.foundation.BorderStroke(1.dp, Color.LightGray)) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("Architecture & Engineering", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodyMedium)
                    Text(
                        text = if (temple.description?.contains("architect", true) == true) 
                            "Known for its distinctive architectural style and structural integrity." 
                        else 
                            "Built using traditional methods that have withstood the test of time.",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary
                    )
                }
            }
        }
    }
}

@Composable
fun SpiritualTab(temple: Temple) {
    Column(verticalArrangement = Arrangement.spacedBy(24.dp)) {
        Card(
            colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF7ED)), // Orange-50
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = OrangePrimary)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "Spiritual Significance", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = Color(0xFF7C2D12))
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = temple.uniqueness?.spiritual ?: "A place of immense spiritual energy.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF7C2D12)
                )
            }
        }

        Section(title = "Deity", icon = Icons.Default.Person) {
             Text(
                 text = temple.deity ?: "Main Deity",
                 style = MaterialTheme.typography.bodyMedium,
                 fontWeight = FontWeight.Bold
             )
             Text(
                 text = "The primary cosmic energy worshipped here.",
                 style = MaterialTheme.typography.bodySmall,
                 color = TextSecondary
             )
        }
    }
}

@Composable
fun Section(
    title: String,
    icon: ImageVector,
    tint: Color = OrangePrimary,
    content: @Composable () -> Unit
) {
    Column {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(bottom = 8.dp)) {
            Icon(imageVector = icon, contentDescription = null, tint = tint, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        }
        content()
    }
}

@Composable
fun TimelineItem(
    title: String,
    description: String,
    isLast: Boolean,
    color: Color
) {
    Row(modifier = Modifier.fillMaxWidth()) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier
                    .size(12.dp)
                    .clip(CircleShape)
                    .background(color)
            )
            if (!isLast) {
                Box(
                    modifier = Modifier
                        .width(2.dp)
                        .height(40.dp)
                        .background(Color.LightGray)
                )
            }
        }
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.padding(bottom = 16.dp)) {
            Text(text = title, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
            Text(text = description, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
        }
    }
}

private fun getCrowdColor(level: String): Color {
    return when (level.lowercase()) {
        "low" -> CrowdLow
        "medium" -> CrowdMedium
        "high" -> CrowdHigh
        else -> CrowdMedium
    }
}
