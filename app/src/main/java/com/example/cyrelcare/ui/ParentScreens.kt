package com.example.cyrelcare.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cyrelcare.model.*

@Composable
fun ChangePasswordDialog(onDismiss: () -> Unit, onConfirm: (String) -> Unit) {
    var newPassword by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }

    AlertDialog(
        onDismissRequest = { /* Don't allow dismiss if mandatory */ },
        title = { Text("Change Password", fontWeight = FontWeight.Bold) },
        text = {
            Column {
                Text("This is your first login. Please set a new password for your account.")
                Spacer(modifier = Modifier.height(16.dp))
                OutlinedTextField(
                    value = newPassword,
                    onValueChange = { newPassword = it },
                    label = { Text("New Password") },
                    visualTransformation = PasswordVisualTransformation(),
                    modifier = Modifier.fillMaxWidth(),
                    colors = blackInputColors(),
                    shape = RoundedCornerShape(12.dp)
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = confirmPassword,
                    onValueChange = { confirmPassword = it },
                    label = { Text("Confirm Password") },
                    visualTransformation = PasswordVisualTransformation(),
                    modifier = Modifier.fillMaxWidth(),
                    colors = blackInputColors(),
                    shape = RoundedCornerShape(12.dp)
                )
                if (error != null) {
                    Text(error!!, color = PrimaryRed, style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(top = 4.dp))
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (newPassword.length < 6) {
                        error = "Password must be at least 6 characters"
                    } else if (newPassword != confirmPassword) {
                        error = "Passwords do not match"
                    } else {
                        onConfirm(newPassword)
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryRed)
            ) {
                Text("Update Password", color = BackgroundWhite)
            }
        }
    )
}

@Composable
fun DashboardScreen(studentName: String, parentAccount: ParentAccount?, onUpdatePassword: (String) -> Unit) {
    var showChangePassword by remember { mutableStateOf(parentAccount?.mustChangePassword == true) }

    if (showChangePassword) {
        ChangePasswordDialog(
            onDismiss = { /* No-op */ },
            onConfirm = { 
                onUpdatePassword(it)
                showChangePassword = false
            }
        )
    }

    CyrelScreen(title = null) {
        // Header Row with Parent/Student Profile
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Welcome, $studentName!",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = PureBlack
                )
                Text(
                    text = "Your child's school journey at a glance",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray
                )
            }
            
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box {
                    Icon(
                        Icons.Default.Face,
                        contentDescription = null,
                        modifier = Modifier.size(64.dp),
                        tint = Color.LightGray
                    )
                    Surface(
                        modifier = Modifier
                            .size(20.dp)
                            .align(Alignment.TopEnd),
                        shape = CircleShape,
                        color = Color(0xFF14A44D) // Green for active/student
                    ) {
                        Icon(
                            Icons.Default.Check,
                            contentDescription = null,
                            modifier = Modifier.padding(2.dp),
                            tint = Color.White
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Quick Stats Main Card for Parent
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Default.AutoGraph,
                        contentDescription = null,
                        tint = Color(0xFF3B71CA),
                        modifier = Modifier.size(28.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        "Latest Highlights",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = PureBlack
                    )
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    ParentHighlightItem(
                        modifier = Modifier.weight(1f),
                        label = "Overall\nRating",
                        value = "4.5",
                        icon = Icons.Default.Star,
                        color = Color(0xFFE4A11B)
                    )
                    ParentHighlightItem(
                        modifier = Modifier.weight(1f),
                        label = "Badges\nEarned",
                        value = "12",
                        icon = Icons.Default.EmojiEvents,
                        color = Color(0xFF14A44D)
                    )
                    ParentHighlightItem(
                        modifier = Modifier.weight(1f),
                        label = "Pending\nFees",
                        value = "₱0",
                        icon = Icons.Default.Payments,
                        color = Color(0xFFDC4C64)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Upcoming School Highlight",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = PureBlack
        )
        
        Spacer(modifier = Modifier.height(12.dp))
        
        // Recent Event Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF0F0F0))
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    Icons.Default.Event,
                    contentDescription = null,
                    modifier = Modifier.size(32.dp),
                    tint = PureBlack
                )
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "Recognition Day",
                            fontWeight = FontWeight.Bold,
                            color = PureBlack
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(
                            Icons.Default.Flag,
                            contentDescription = null,
                            tint = Color.Red,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                    Text(
                        text = "March 30 | School Grounds",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.DarkGray
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = "Weekly Summary",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = PureBlack
        )
        Spacer(modifier = Modifier.height(12.dp))
        DashboardItem(title = "Latest Progress", content = "Reading: ⭐⭐⭐⭐ | Writing: ⭐⭐⭐", icon = Icons.Default.List)
    }
}

@Composable
fun ParentHighlightItem(modifier: Modifier = Modifier, label: String, value: String, icon: ImageVector, color: Color) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        color = Color(0xFFF8F9FA),
        border = null
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = Color.Gray,
                lineHeight = 12.sp
            )
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                Text(
                    text = value,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = PureBlack
                )
                Icon(
                    icon,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                    tint = color
                )
            }
        }
    }
}

@Composable
fun DashboardItem(title: String, content: String, icon: ImageVector) {
    CyrelCard {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(AccentBeige, RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = PrimaryRed)
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(text = title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = PureBlack)
                Text(text = content, style = MaterialTheme.typography.bodyMedium, color = PureBlack)
            }
        }
    }
}

@Composable
fun ProgressTrackerScreen(progressList: List<Progress>) {
    CyrelScreen(title = "📊 Progress Tracker") {
        progressList.forEach { progress ->
            ProgressCard(progress)
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
fun ProgressCard(progress: Progress) {
    CyrelCard {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = progress.week, fontWeight = FontWeight.ExtraBold, color = PrimaryRed, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(8.dp))
            RatingRow("Reading", progress.reading)
            RatingRow("Writing", progress.writing)
            RatingRow("Behavior", progress.behavior)
            
            Spacer(modifier = Modifier.height(12.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(AccentBeige, RoundedCornerShape(8.dp))
                    .padding(12.dp)
            ) {
                Column {
                    Text("Teacher Comment", style = MaterialTheme.typography.labelSmall, color = PrimaryRed, fontWeight = FontWeight.Bold)
                    Text(text = "\"${progress.teacherComment}\"", style = MaterialTheme.typography.bodyMedium, color = PureBlack)
                }
            }
        }
    }
}

@Composable
fun RatingRow(label: String, rating: Int) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, style = MaterialTheme.typography.bodyMedium, color = PureBlack)
        Text("⭐".repeat(rating), color = PrimaryRed)
    }
}

@Composable
fun ScheduleScreen(schedules: List<Schedule>, events: List<Event>) {
    CyrelScreen(title = "📅 Schedule & Events") {
        Text("Weekly Class Schedule", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = PrimaryRed)
        Spacer(modifier = Modifier.height(8.dp))
        schedules.forEach { schedule ->
            CyrelCard(modifier = Modifier.padding(vertical = 4.dp)) {
                ListItem(
                    headlineContent = { Text("${schedule.day}: ${schedule.subject}", fontWeight = FontWeight.Bold, color = PureBlack) },
                    supportingContent = { Text(schedule.time, color = PureBlack) },
                    colors = ListItemDefaults.colors(containerColor = Color.Transparent)
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
        Text("Upcoming Events", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = PrimaryRed)
        Spacer(modifier = Modifier.height(8.dp))
        events.forEach { event ->
            CyrelCard(modifier = Modifier.padding(vertical = 4.dp)) {
                ListItem(
                    headlineContent = { Text(event.name, fontWeight = FontWeight.Bold, color = PureBlack) },
                    supportingContent = { Text(event.date, color = PureBlack) },
                    leadingContent = { Icon(Icons.Default.DateRange, contentDescription = null, tint = PrimaryRed) },
                    colors = ListItemDefaults.colors(containerColor = Color.Transparent)
                )
            }
        }
    }
}

@Composable
fun RewardsScreen(rewards: List<Reward>) {
    CyrelScreen(title = "🏆 Rewards System") {
        rewards.forEach { reward ->
            CyrelCard {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(reward.icon, fontSize = 40.sp)
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text(reward.name, fontWeight = FontWeight.Bold, color = PureBlack)
                        Text(reward.description, style = MaterialTheme.typography.bodySmall, color = PureBlack)
                    }
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
fun NotificationsScreen(notifications: List<Notification>) {
    CyrelScreen(title = "🔔 Notifications") {
        notifications.forEach { note ->
            CyrelCard {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Notifications, contentDescription = null, tint = PrimaryRed, modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(note.title, fontWeight = FontWeight.Bold, color = PureBlack)
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(note.message, color = PureBlack, style = MaterialTheme.typography.bodyMedium)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(note.date, style = MaterialTheme.typography.labelSmall, color = PrimaryRed, fontWeight = FontWeight.Bold)
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
fun PaymentTrackerScreen(balance: String, payments: List<Payment>) {
    CyrelScreen(title = "🧾 Payment Tracker") {
        CyrelCard(containerColor = PrimaryRed) {
            Column(modifier = Modifier.padding(24.dp)) {
                Text("Outstanding Balance", color = Color.White.copy(alpha = 0.8f), style = MaterialTheme.typography.labelLarge)
                Spacer(modifier = Modifier.height(4.dp))
                Text("₱$balance", style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold, color = BackgroundWhite)
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        Text("Payment History", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = PureBlack)
        Spacer(modifier = Modifier.height(8.dp))
        
        payments.forEach { payment ->
            CyrelCard(modifier = Modifier.padding(vertical = 4.dp)) {
                ListItem(
                    headlineContent = { Text("Payment of ₱${payment.amount}", fontWeight = FontWeight.Bold, color = PureBlack) },
                    supportingContent = { Text("Date: ${payment.date}", color = PureBlack) },
                    leadingContent = { Icon(Icons.Default.AccountBalance, contentDescription = null, tint = PrimaryRed) },
                    colors = ListItemDefaults.colors(containerColor = Color.Transparent)
                )
            }
        }
    }
}
