package com.example.cyrelcare.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

// --- Design System Colors ---
val PrimaryRed = Color(0xFFC22323)
val BackgroundWhite = Color(0xFFFFFFFF)
val LightGrayBackground = Color(0xFFF8F8F8)
val AccentBeige = Color(0xFFF2E8E8)
val PureBlack = Color(0xFF000000)

@Composable
fun blackInputColors() = OutlinedTextFieldDefaults.colors(
    focusedTextColor = PureBlack,
    unfocusedTextColor = PureBlack,
    focusedBorderColor = PrimaryRed,
    unfocusedBorderColor = Color.LightGray,
    focusedLabelColor = PureBlack,
    unfocusedLabelColor = PureBlack,
    cursorColor = PureBlack
)

@Composable
fun CyrelScreen(
    title: String? = null,
    scrollable: Boolean = true,
    content: @Composable ColumnScope.() -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundWhite)
    ) {
        // Decorative Shape in margin
        Canvas(modifier = Modifier.fillMaxSize()) {
            val path = Path().apply {
                moveTo(size.width, size.height * 0.7f)
                quadraticBezierTo(
                    size.width * 0.8f, size.height * 0.85f,
                    size.width, size.height
                )
                close()
            }
            drawPath(path, color = AccentBeige)
        }

        // Top-left decorative shape
        Box(
            modifier = Modifier
                .size(150.dp)
                .offset(x = (-75).dp, y = (-75).dp)
                .clip(CircleShape)
                .background(AccentBeige.copy(alpha = 0.6f))
        )

        Column(modifier = Modifier.fillMaxSize()) {
            if (title != null) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = PureBlack,
                    modifier = Modifier.padding(top = 24.dp, start = 16.dp, end = 16.dp, bottom = 8.dp)
                )
            }
            if (scrollable) {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    item {
                        Column(content = content)
                    }
                }
            } else {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    content = content
                )
            }
        }
    }
}

@Composable
fun CyrelCard(
    modifier: Modifier = Modifier,
    containerColor: Color = LightGrayBackground,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = containerColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        content = content
    )
}
