package com.yatra.templetrip.ui.screens.chatbot

import androidx.compose.animation.*
import coil.compose.AsyncImage
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.SmartToy
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.hilt.navigation.compose.hiltViewModel
import com.yatra.templetrip.data.api.ChatMessage
import com.yatra.templetrip.ui.theme.*

@Composable
fun ChatbotFab(
    onClick: () -> Unit,
    expanded: Boolean = false
) {
    if (!expanded) {
        FloatingActionButton(
            onClick = onClick,
            containerColor = White,
            contentColor = OrangePrimary,
            modifier = Modifier
                .padding(16.dp)
                .size(64.dp)
                .border(2.dp, OrangePrimary.copy(alpha = 0.3f), CircleShape),
            elevation = FloatingActionButtonDefaults.elevation(8.dp)
        ) {
            Box {
                AsyncImage(
                    model = "https://tirthayatra.vercel.app/nandi-icon.png",
                    contentDescription = "Chat with Nandi",
                    modifier = Modifier.size(32.dp)
                )
                // Online Indicator
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .offset(x = 2.dp, y = (-2).dp)
                        .size(12.dp)
                        .background(com.yatra.templetrip.ui.theme.Success, CircleShape)
                        .border(2.dp, White, CircleShape)
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatWindow(
    onDismiss: () -> Unit,
    viewModel: ChatbotViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val listState = rememberLazyListState()
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    LaunchedEffect(uiState.messages.size) {
        listState.animateScrollToItem(uiState.messages.size)
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        // Default drag handle is used automatically
        containerColor = BackgroundWhite,
        modifier = Modifier.fillMaxHeight(0.95f),
        // IMPORTANT: Let Scaffold handle insets naturally
        contentWindowInsets = { WindowInsets(0, 0, 0, 0) } 
    ) {
        Scaffold(
            topBar = { ChatHeader(onDismiss) },
            bottomBar = {
                ChatInput(
                    value = uiState.inputText,
                    onValueChange = viewModel::onInputChange,
                    onSend = { viewModel.sendMessage() },
                    isLoading = uiState.isLoading
                )
            },
            containerColor = Color.Transparent,
            // Use IME insets for the Scaffold so it resizes/pads correctly
            contentWindowInsets = WindowInsets.ime
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {
                // Messages
                Box(modifier = Modifier.weight(1f)) {
                    LazyColumn(
                        state = listState,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 16.dp),
                        contentPadding = PaddingValues(top = 16.dp, bottom = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        items(uiState.messages) { message ->
                            ChatBubble(message)
                        }
                        
                        if (uiState.isLoading) {
                            item {
                                TypingIndicator()
                            }
                        }
                    }
                }

                // Quick Actions
                if (uiState.messages.size <= 2 && !uiState.isLoading) {
                    QuickActions(onAction = { viewModel.sendMessage(it) })
                }
            }
        }
    }
}

@Composable
fun ChatHeader(onDismiss: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Brush.horizontalGradient(
                    colors = listOf(OrangePrimary, Color(0xFFFF5722)) // Orange to Red-Orange
                )
            )
            .padding(16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Avatar
            Surface(
                shape = CircleShape,
                color = White.copy(alpha = 0.2f),
                modifier = Modifier.size(40.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, White.copy(alpha = 0.3f))
            ) {
                AsyncImage(
                    model = "https://tirthayatra.vercel.app/nandi-icon.png",
                    contentDescription = null,
                    modifier = Modifier.padding(4.dp).fillMaxSize()
                )
            }
            
            Spacer(modifier = Modifier.width(12.dp))
            
            Column {
                Text(
                    text = "Nandi",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = White
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(6.dp)
                            .background(com.yatra.templetrip.ui.theme.Success, CircleShape)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Divine Guide • Always here",
                        style = MaterialTheme.typography.labelSmall,
                        color = White.copy(alpha = 0.9f)
                    )
                }
            }
            
            Spacer(modifier = Modifier.weight(1f))
            
            // Close button removed as per request (swipe down to dismiss)
        }
    }
}

@Composable
fun ChatBubble(message: ChatMessage) {
    val isUser = message.role == "user"
    
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start
    ) {
        if (!isUser) {
            // Bot Avatar
            Surface(
                shape = CircleShape,
                color = OrangeSurface,
                modifier = Modifier.size(32.dp).align(Alignment.Bottom),
                border = androidx.compose.foundation.BorderStroke(1.dp, OrangePrimary.copy(alpha = 0.3f))
            ) {
                AsyncImage(
                    model = "https://tirthayatra.vercel.app/nandi-icon.png",
                    contentDescription = null,
                    modifier = Modifier.padding(4.dp).fillMaxSize()
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
        }

        Surface(
            shape = if (isUser) 
                RoundedCornerShape(20.dp, 20.dp, 4.dp, 20.dp)
            else 
                RoundedCornerShape(20.dp, 20.dp, 20.dp, 4.dp),
            color = if (isUser) OrangePrimary else White,
            modifier = Modifier.widthIn(max = 280.dp),
            shadowElevation = 1.dp
        ) {
            Text(
                text = formatMessage(message.content),
                style = MaterialTheme.typography.bodyMedium,
                color = if (isUser) White else TextPrimary,
                modifier = Modifier.padding(12.dp)
            )
        }
        
        if (isUser) {
            Spacer(modifier = Modifier.width(8.dp))
            // User Avatar (Checkmark or initial)
            Surface(
                shape = CircleShape,
                color = Color(0xFF3B82F6), // Blue
                modifier = Modifier.size(32.dp).align(Alignment.Bottom)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text("U", color = White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }
            }
        }
    }
}

@Composable
fun TypingIndicator() {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(start = 40.dp) // Offset for avatar
    ) {
        Surface(
            shape = RoundedCornerShape(20.dp, 20.dp, 20.dp, 4.dp),
            color = White,
            shadowElevation = 1.dp
        ) {
            Row(
                 modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                 horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                 repeat(3) {
                     Box(
                         modifier = Modifier
                             .size(8.dp)
                             .background(OrangePrimary.copy(alpha = 0.6f), CircleShape)
                     )
                 }
            }
        }
    }
}

@Composable
fun QuickActions(onAction: (String) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        listOf("Temple timings", "Best time to visit", "Crowd status").forEach { action ->
            Surface(
                shape = CircleShape,
                color = BackgroundWhite,
                border = androidx.compose.foundation.BorderStroke(1.dp, Color.LightGray),
                modifier = Modifier.clickable { onAction(action) }
            ) {
                Text(
                    text = action,
                    style = MaterialTheme.typography.labelSmall,
                    color = TextSecondary,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                )
            }
        }
    }
}

@Composable
fun ChatInput(
    value: String,
    onValueChange: (String) -> Unit,
    onSend: () -> Unit,
    isLoading: Boolean
) {
    Surface(
        color = White,
        shadowElevation = 8.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .windowInsetsPadding(WindowInsets.navigationBars.union(WindowInsets.ime))
                .padding(16.dp) // Standard padding
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = value,
                onValueChange = onValueChange,
                placeholder = { Text("Ask about temples...", style = MaterialTheme.typography.bodyMedium, color = TextSecondary) },
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 50.dp), // Adjust height
                shape = RoundedCornerShape(24.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedBorderColor = Color.LightGray,
                    focusedBorderColor = OrangePrimary,
                    cursorColor = OrangePrimary
                ),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                keyboardActions = KeyboardActions(onSend = { onSend() }),
                singleLine = true
            )
            
            Spacer(modifier = Modifier.width(8.dp))
            
            FloatingActionButton(
                onClick = onSend,
                containerColor = OrangePrimary,
                contentColor = White,
                modifier = Modifier.size(48.dp),
                shape = CircleShape,
                elevation = FloatingActionButtonDefaults.elevation(0.dp)
            ) {
                if (isLoading) {
                    CircularProgressIndicator(color = White, modifier = Modifier.size(24.dp))
                } else {
                    Icon(Icons.AutoMirrored.Filled.Send, contentDescription = "Send", modifier = Modifier.size(20.dp))
                }
            }
        }
    }
}

// Helper to bold content between ** **
fun formatMessage(content: String): androidx.compose.ui.text.AnnotatedString {
    return buildAnnotatedString {
        val parts = content.split("**")
        parts.forEachIndexed { index, part ->
            if (index % 2 == 1) {
                withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                    append(part)
                }
            } else {
                append(part)
            }
        }
    }
}
