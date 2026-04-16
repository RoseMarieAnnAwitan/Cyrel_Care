package com.example.cyrelcare.ui

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.cyrelcare.Screen
import com.example.cyrelcare.model.*

@Composable
fun TeacherDashboardScreen(onNavigate: (Screen) -> Unit) {
    var profileImageUri by remember { mutableStateOf<Uri?>(null) }
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        profileImageUri = uri
    }

    CyrelScreen(title = null) {
        // Header Row with Profile
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Teacher Dashboard",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = PureBlack
                )
                Text(
                    text = "Classroom Overview & Quick Actions",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray
                )
            }
            
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    modifier = Modifier.clickable { launcher.launch("image/*") }
                ) {
                    // Profile Placeholder or Selected Image
                    if (profileImageUri == null) {
                        Icon(
                            Icons.Default.AccountCircle,
                            contentDescription = "Upload Profile Picture",
                            modifier = Modifier.size(64.dp),
                            tint = Color.LightGray
                        )
                    } else {
                        AsyncImage(
                            model = profileImageUri,
                            contentDescription = "Profile Picture",
                            modifier = Modifier
                                .size(64.dp)
                                .clip(CircleShape),
                            contentScale = ContentScale.Crop
                        )
                    }
                    
                    // Graduation cap badge
                    Surface(
                        modifier = Modifier
                            .size(20.dp)
                            .align(Alignment.TopEnd),
                        shape = CircleShape,
                        color = Color(0xFF1A5276)
                    ) {
                        Icon(
                            Icons.Default.School,
                            contentDescription = null,
                            modifier = Modifier.padding(2.dp),
                            tint = Color.White
                        )
                    }
                }
                Text(
                    text = "Good Morning!",
                    style = MaterialTheme.typography.labelSmall,
                    textAlign = TextAlign.End,
                    color = PureBlack,
                    lineHeight = 12.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Quick Stats Main Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Default.Info,
                        contentDescription = null,
                        tint = Color(0xFF1A5276),
                        modifier = Modifier.size(28.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        "Quick Stats",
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
                    QuickStatItem(
                        modifier = Modifier.weight(1f),
                        label = "Students\nRegistered",
                        value = "5",
                        icon = Icons.Default.Person
                    )
                    QuickStatItem(
                        modifier = Modifier.weight(1f),
                        label = "Pending\nAnnouncements",
                        value = "3",
                        icon = Icons.Default.Notifications
                    )
                    QuickStatItem(
                        modifier = Modifier.weight(1f),
                        label = "Progress\nReports Due",
                        value = "5",
                        icon = Icons.Default.Assessment
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Recent School Event",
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
                    Icons.Default.CalendarToday,
                    contentDescription = null,
                    modifier = Modifier.size(32.dp),
                    tint = PureBlack
                )
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "General Assembly",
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
                        text = "9:00 AM | Covered Court",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.DarkGray
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        // Action Buttons Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            DashboardActionButton(
                modifier = Modifier.weight(1f),
                text = "Post\nAnnouncement",
                icon = Icons.Default.Campaign,
                containerColor = Color(0xFF3B71CA),
                onClick = { onNavigate(Screen.Notifications) }
            )
            DashboardActionButton(
                modifier = Modifier.weight(1f),
                text = "Create Progress\nReport",
                icon = Icons.Default.Edit,
                containerColor = Color(0xFFDC4C64),
                onClick = { onNavigate(Screen.Progress) }
            )
            DashboardActionButton(
                modifier = Modifier.weight(1f),
                text = "Register\nStudent",
                icon = Icons.Default.PersonAdd,
                containerColor = Color(0xFF14A44D),
                onClick = { onNavigate(Screen.Students) }
            )
        }
    }
}

@Composable
fun QuickStatItem(modifier: Modifier = Modifier, label: String, value: String, icon: ImageVector) {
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
                    tint = Color.Gray
                )
            }
        }
    }
}

@Composable
fun DashboardActionButton(
    modifier: Modifier = Modifier,
    text: String,
    icon: ImageVector,
    containerColor: Color,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = modifier.height(110.dp),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(containerColor = containerColor),
        contentPadding = PaddingValues(8.dp)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(
                icon,
                contentDescription = null,
                modifier = Modifier.size(36.dp),
                tint = Color.White
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = text,
                textAlign = TextAlign.Center,
                fontSize = 12.sp,
                lineHeight = 14.sp,
                color = Color.White
            )
        }
    }
}

@Composable
fun TeacherStudentManagementScreen(students: List<Student>, onAdd: (Student) -> Unit) {
    var name by remember { mutableStateOf("") }
    var parentName by remember { mutableStateOf("") }
    var parentEmail by remember { mutableStateOf("") }
    var grade by remember { mutableStateOf("") }
    var section by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var contactNumber by remember { mutableStateOf("") }

    CyrelScreen(title = "Student Management") {
        CyrelCard {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Register New Student", fontWeight = FontWeight.Bold, color = PrimaryRed)
                Spacer(modifier = Modifier.height(12.dp))
                OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Student Name") }, modifier = Modifier.fillMaxWidth(), colors = blackInputColors())
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = grade, onValueChange = { grade = it }, label = { Text("Grade") }, modifier = Modifier.weight(1f), colors = blackInputColors())
                    OutlinedTextField(value = section, onValueChange = { section = it }, label = { Text("Section") }, modifier = Modifier.weight(1f), colors = blackInputColors())
                }
                OutlinedTextField(value = parentName, onValueChange = { parentName = it }, label = { Text("Parent Name") }, modifier = Modifier.fillMaxWidth(), colors = blackInputColors())
                OutlinedTextField(value = parentEmail, onValueChange = { parentEmail = it }, label = { Text("Parent Email") }, modifier = Modifier.fillMaxWidth(), colors = blackInputColors())
                OutlinedTextField(value = contactNumber, onValueChange = { contactNumber = it }, label = { Text("Contact Number") }, modifier = Modifier.fillMaxWidth(), colors = blackInputColors())
                OutlinedTextField(value = address, onValueChange = { address = it }, label = { Text("Home Address") }, modifier = Modifier.fillMaxWidth(), colors = blackInputColors())
                
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = {
                        if (name.isNotBlank() && parentEmail.isNotBlank()) {
                            onAdd(Student(
                                name = name,
                                parentName = parentName,
                                parentEmail = parentEmail,
                                grade = "$grade - $section",
                                contactNumber = contactNumber,
                                address = address
                            ))
                            name = ""; parentName = ""; parentEmail = ""; grade = ""; section = ""; contactNumber = ""; address = ""
                        }
                    },
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryRed),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Register Student", color = BackgroundWhite)
                }
            }
        }
        
        Spacer(modifier = Modifier.height(32.dp))
        Text("Registered Students", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = PureBlack)
        Spacer(modifier = Modifier.height(8.dp))
        students.forEach { student ->
            CyrelCard(modifier = Modifier.padding(vertical = 4.dp)) {
                ListItem(
                    headlineContent = { Text(student.name, fontWeight = FontWeight.Bold, color = PureBlack) },
                    supportingContent = { Text("${student.grade} - Parent: ${student.parentName}") },
                    leadingContent = { Icon(Icons.Default.AccountCircle, tint = PrimaryRed, contentDescription = null) },
                    colors = ListItemDefaults.colors(containerColor = Color.Transparent)
                )
            }
        }
    }
}

@Composable
fun StudentDropdown(students: List<Student>, selectedStudent: Student?, onSelect: (Student) -> Unit) {
    var expanded by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxWidth()) {
        OutlinedTextField(
            value = selectedStudent?.name ?: "Select Student",
            onValueChange = {},
            readOnly = true,
            label = { Text("Select Student", color = PureBlack) },
            modifier = Modifier.fillMaxWidth(),
            trailingIcon = {
                IconButton(onClick = { expanded = true }) {
                    Icon(Icons.Default.ArrowDropDown, contentDescription = null, tint = PrimaryRed)
                }
            },
            colors = blackInputColors(),
            shape = RoundedCornerShape(12.dp)
        )
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            students.forEach { student ->
                DropdownMenuItem(
                    text = { Text(student.name, color = PureBlack) },
                    onClick = {
                        onSelect(student)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
fun TeacherProgressInputScreen(students: List<Student>, onAdd: (Progress) -> Unit) {
    var selectedStudent by remember { mutableStateOf<Student?>(null) }
    var week by remember { mutableStateOf("") }
    var reading by remember { mutableStateOf(5) }
    var writing by remember { mutableStateOf(5) }
    var behavior by remember { mutableStateOf(5) }
    var numeracy by remember { mutableStateOf(5) }
    var participation by remember { mutableStateOf(5) }
    var comment by remember { mutableStateOf("") }

    CyrelScreen(title = null) {
        Text(
            text = "Post Progress Report",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = PureBlack
        )
        Text(
            text = "Evaluate student performance for the current week",
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Gray
        )
        
        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Person, contentDescription = null, tint = Color(0xFFDC4C64))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Student Selection", fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.height(12.dp))
                StudentDropdown(students, selectedStudent) { selectedStudent = it }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                OutlinedTextField(
                    value = week,
                    onValueChange = { week = it },
                    label = { Text("Week / Period") },
                    placeholder = { Text("e.g. Week 5 or Midterm") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = blackInputColors(),
                    shape = RoundedCornerShape(12.dp),
                    leadingIcon = { Icon(Icons.Default.DateRange, contentDescription = null) }
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFE4A11B))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Performance Ratings", fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.height(16.dp))
                
                TeacherSlider("Reading Skills", Icons.Default.MenuBook, reading) { reading = it }
                TeacherSlider("Writing Skills", Icons.Default.Edit, writing) { writing = it }
                TeacherSlider("Numeracy Skills", Icons.Default.Calculate, numeracy) { numeracy = it }
                TeacherSlider("Class Participation", Icons.Default.Groups, participation) { participation = it }
                TeacherSlider("Behavior", Icons.Default.Mood, behavior) { behavior = it }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Comment, contentDescription = null, tint = Color(0xFF3B71CA))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Teacher Feedback", fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.height(12.dp))
                OutlinedTextField(
                    value = comment,
                    onValueChange = { comment = it },
                    label = { Text("Your comments...") },
                    modifier = Modifier.fillMaxWidth().height(120.dp),
                    colors = blackInputColors(),
                    shape = RoundedCornerShape(12.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                selectedStudent?.let {
                    onAdd(Progress(studentId = it.id, week = week, reading = reading, writing = writing, behavior = behavior, teacherComment = comment))
                    week = ""; comment = ""
                }
            },
            enabled = selectedStudent != null && week.isNotBlank(),
            modifier = Modifier.fillMaxWidth().height(56.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFDC4C64)),
            shape = RoundedCornerShape(28.dp)
        ) {
            Icon(Icons.Default.CloudUpload, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Publish Progress Report", fontWeight = FontWeight.Bold, fontSize = 16.sp)
        }
    }
}

@Composable
fun TeacherSlider(label: String, icon: ImageVector, value: Int, onValueChange: (Int) -> Unit) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(icon, contentDescription = null, modifier = Modifier.size(18.dp), tint = Color.Gray)
                Spacer(modifier = Modifier.width(8.dp))
                Text(label, color = PureBlack, fontWeight = FontWeight.Medium)
            }
            Text(
                text = "⭐".repeat(value),
                color = Color(0xFFE4A11B),
                fontWeight = FontWeight.Bold
            )
        }
        Slider(
            value = value.toFloat(), 
            onValueChange = { onValueChange(it.toInt()) }, 
            valueRange = 1f..5f, 
            steps = 3,
            colors = SliderDefaults.colors(
                thumbColor = Color(0xFFDC4C64),
                activeTrackColor = Color(0xFFDC4C64),
                inactiveTrackColor = Color(0xFFF0F0F0)
            )
        )
    }
}

@Composable
fun TeacherScheduleScreen(students: List<Student>, onAddSchedule: (Schedule) -> Unit, onAddEvent: (Event) -> Unit) {
    var selectedStudent by remember { mutableStateOf<Student?>(null) }
    var day by remember { mutableStateOf("") }
    var time by remember { mutableStateOf("") }
    var subject by remember { mutableStateOf("") }
    
    var eventName by remember { mutableStateOf("") }
    var eventDate by remember { mutableStateOf("") }
    var eventLocation by remember { mutableStateOf("") }

    CyrelScreen(title = "Schedule Management") {
        Text("Update Individual Schedule", fontWeight = FontWeight.Bold, color = PrimaryRed)
        CyrelCard {
            Column(modifier = Modifier.padding(16.dp)) {
                StudentDropdown(students, selectedStudent) { selectedStudent = it }
                OutlinedTextField(value = day, onValueChange = { day = it }, label = { Text("Day") }, placeholder = { Text("Monday") }, modifier = Modifier.fillMaxWidth(), colors = blackInputColors())
                OutlinedTextField(value = time, onValueChange = { time = it }, label = { Text("Time") }, placeholder = { Text("8:00 AM - 9:00 AM") }, modifier = Modifier.fillMaxWidth(), colors = blackInputColors())
                OutlinedTextField(value = subject, onValueChange = { subject = it }, label = { Text("Subject") }, modifier = Modifier.fillMaxWidth(), colors = blackInputColors())
                Button(onClick = {
                    selectedStudent?.let {
                        onAddSchedule(Schedule(studentId = it.id, day = day, time = time, subject = subject))
                        day = ""; time = ""; subject = ""
                    }
                }, modifier = Modifier.padding(top = 12.dp).fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = PrimaryRed)) { Text("Add to Schedule", color = BackgroundWhite) }
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        Text("Add School Event", fontWeight = FontWeight.Bold, color = PrimaryRed)
        CyrelCard {
            Column(modifier = Modifier.padding(16.dp)) {
                OutlinedTextField(value = eventName, onValueChange = { eventName = it }, label = { Text("Event Name") }, modifier = Modifier.fillMaxWidth(), colors = blackInputColors())
                OutlinedTextField(value = eventDate, onValueChange = { eventDate = it }, label = { Text("Date") }, modifier = Modifier.fillMaxWidth(), colors = blackInputColors())
                OutlinedTextField(value = eventLocation, onValueChange = { eventLocation = it }, label = { Text("Location") }, modifier = Modifier.fillMaxWidth(), colors = blackInputColors())
                Button(onClick = {
                    onAddEvent(Event(name = eventName, date = eventDate, location = eventLocation))
                    eventName = ""; eventDate = ""; eventLocation = ""
                }, modifier = Modifier.padding(top = 12.dp).fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = PrimaryRed)) { Text("Post Event", color = BackgroundWhite) }
            }
        }
    }
}

@Composable
fun TeacherRewardsScreen(students: List<Student>, onAdd: (Reward) -> Unit) {
    var selectedStudent by remember { mutableStateOf<Student?>(null) }
    var name by remember { mutableStateOf("") }
    var desc by remember { mutableStateOf("") }
    var icon by remember { mutableStateOf("⭐") }

    CyrelScreen(title = "Reward Assignment") {
        CyrelCard {
            Column(modifier = Modifier.padding(16.dp)) {
                StudentDropdown(students, selectedStudent) { selectedStudent = it }
                Spacer(modifier = Modifier.height(16.dp))
                OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Reward Name", color = PureBlack) }, modifier = Modifier.fillMaxWidth(), colors = blackInputColors())
                OutlinedTextField(value = desc, onValueChange = { desc = it }, label = { Text("Description", color = PureBlack) }, modifier = Modifier.fillMaxWidth(), colors = blackInputColors())
                OutlinedTextField(value = icon, onValueChange = { icon = it }, label = { Text("Badge Emoji", color = PureBlack) }, modifier = Modifier.fillMaxWidth(), colors = blackInputColors())
                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = {
                    selectedStudent?.let {
                        onAdd(Reward(studentId = it.id, name = name, description = desc, icon = icon))
                        name = ""
                        desc = ""
                    }
                }, modifier = Modifier.fillMaxWidth().height(50.dp), colors = ButtonDefaults.buttonColors(containerColor = PrimaryRed), shape = RoundedCornerShape(12.dp)) { Text("Assign Badge", color = BackgroundWhite) }
            }
        }
    }
}

@Composable
fun TeacherNotificationsScreen(students: List<Student>, onAdd: (Notification) -> Unit) {
    var selectedStudent by remember { mutableStateOf<Student?>(null) }
    var isSchoolWide by remember { mutableStateOf(true) }
    var title by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("") }

    CyrelScreen(title = "Send Alerts") {
        CyrelCard {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = isSchoolWide, onCheckedChange = { isSchoolWide = it }, colors = CheckboxDefaults.colors(checkedColor = PrimaryRed))
                    Text("School-wide announcement", color = PureBlack)
                }
                if (!isSchoolWide) {
                    StudentDropdown(students, selectedStudent) { selectedStudent = it }
                }
                OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Alert Title", color = PureBlack) }, modifier = Modifier.fillMaxWidth(), colors = blackInputColors())
                OutlinedTextField(value = message, onValueChange = { message = it }, label = { Text("Alert Message", color = PureBlack) }, modifier = Modifier.fillMaxWidth(), colors = blackInputColors())
                OutlinedTextField(value = date, onValueChange = { date = it }, label = { Text("Date", color = PureBlack) }, modifier = Modifier.fillMaxWidth(), colors = blackInputColors())
                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = {
                    val studentId = if (isSchoolWide) null else selectedStudent?.id
                    onAdd(Notification(studentId = studentId, title = title, message = message, date = date))
                    title = ""
                    message = ""
                    date = ""
                }, modifier = Modifier.fillMaxWidth().height(50.dp), colors = ButtonDefaults.buttonColors(containerColor = PrimaryRed), shape = RoundedCornerShape(12.dp)) { Text("Send Notification", color = BackgroundWhite) }
            }
        }
    }
}

@Composable
fun TeacherPaymentScreen(students: List<Student>, onAdd: (Payment) -> Unit) {
    var selectedStudent by remember { mutableStateOf<Student?>(null) }
    var amount by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    CyrelScreen(title = "Record Payment") {
        CyrelCard {
            Column(modifier = Modifier.padding(16.dp)) {
                StudentDropdown(students, selectedStudent) { selectedStudent = it }
                Spacer(modifier = Modifier.height(16.dp))
                OutlinedTextField(value = amount, onValueChange = { amount = it }, label = { Text("Amount (₱)", color = PureBlack) }, modifier = Modifier.fillMaxWidth(), colors = blackInputColors())
                OutlinedTextField(value = date, onValueChange = { date = it }, label = { Text("Date", color = PureBlack) }, modifier = Modifier.fillMaxWidth(), colors = blackInputColors())
                OutlinedTextField(value = description, onValueChange = { description = it }, label = { Text("Payment Description", color = PureBlack) }, modifier = Modifier.fillMaxWidth(), colors = blackInputColors())
                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = {
                    selectedStudent?.let {
                        onAdd(Payment(studentId = it.id, date = date, amount = amount, description = description))
                        amount = ""
                        date = ""
                        description = ""
                    }
                }, modifier = Modifier.padding(top = 8.dp).fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = PrimaryRed)) { Text("Save Record", color = BackgroundWhite) }
            }
        }
    }
}
