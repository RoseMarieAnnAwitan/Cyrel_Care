@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.cyrelcare

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.cyrelcare.model.*
import com.example.cyrelcare.ui.*
import com.example.cyrelcare.ui.theme.CyrelCareTheme
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.launch
import java.util.UUID

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CyrelCareTheme {
                MainApp()
            }
        }
    }
}

enum class UserRole { PARENT, TEACHER }

sealed class Screen(val title: String, val icon: ImageVector) {
    object Dashboard : Screen("Home", Icons.Default.Home)
    object Students : Screen("Students", Icons.Default.AccountCircle)
    object Progress : Screen("Progress", Icons.Default.Info)
    object Schedule : Screen("Schedule", Icons.Default.DateRange)
    object Rewards : Screen("Rewards", Icons.Default.Star)
    object Notifications : Screen("Alerts", Icons.Default.Notifications)
    object Payment : Screen("Payment", Icons.Default.AccountBox)
}

@Composable
fun MainApp() {
    val context = LocalContext.current
    val auth = remember { FirebaseAuth.getInstance() }
    val db = remember { FirebaseFirestore.getInstance() }
    
    var isLoggedIn by remember { mutableStateOf(auth.currentUser != null) }
    var isRegistering by remember { mutableStateOf(false) }
    var userRole by remember { mutableStateOf(UserRole.TEACHER) } // Default, will be fetched
    var loggedInUserEmail by remember { mutableStateOf(auth.currentUser?.email) }
    var currentScreen by remember { mutableStateOf<Screen>(Screen.Dashboard) }
    
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    // Firestore Real-time Updates
    val students = remember { mutableStateListOf<Student>() }
    val parentAccounts = remember { mutableStateListOf<ParentAccount>() }
    val progressList = remember { mutableStateListOf<Progress>() }
    val schedules = remember { mutableStateListOf<Schedule>() }
    val events = remember { mutableStateListOf<Event>() }
    val rewards = remember { mutableStateListOf<Reward>() }
    val notifications = remember { mutableStateListOf<Notification>() }
    val payments = remember { mutableStateListOf<Payment>() }
    val teachers = remember { mutableStateListOf<Teacher>() }

    LaunchedEffect(isLoggedIn) {
        if (isLoggedIn) {
            val currentUser = auth.currentUser
            if (currentUser != null) {
                loggedInUserEmail = currentUser.email
                // Fetch user role from 'users' collection
                db.collection("users").document(currentUser.uid).get()
                    .addOnSuccessListener { document ->
                        val roleStr = document.getString("role")
                        userRole = if (roleStr == "PARENT") UserRole.PARENT else UserRole.TEACHER
                    }
            }
        }
    }

    LaunchedEffect(Unit) {
        db.collection("students").addSnapshotListener { value, _ ->
            students.clear()
            value?.toObjects(Student::class.java)?.let { students.addAll(it) }
        }
        db.collection("parentAccounts").addSnapshotListener { value, _ ->
            parentAccounts.clear()
            value?.toObjects(ParentAccount::class.java)?.let { parentAccounts.addAll(it) }
        }
        db.collection("progress").addSnapshotListener { value, _ ->
            progressList.clear()
            value?.toObjects(Progress::class.java)?.let { progressList.addAll(it) }
        }
        db.collection("schedules").addSnapshotListener { value, _ ->
            schedules.clear()
            value?.toObjects(Schedule::class.java)?.let { schedules.addAll(it) }
        }
        db.collection("events").addSnapshotListener { value, _ ->
            events.clear()
            value?.toObjects(Event::class.java)?.let { events.addAll(it) }
        }
        db.collection("rewards").addSnapshotListener { value, _ ->
            rewards.clear()
            value?.toObjects(Reward::class.java)?.let { rewards.addAll(it) }
        }
        db.collection("notifications").addSnapshotListener { value, _ ->
            notifications.clear()
            value?.toObjects(Notification::class.java)?.let { notifications.addAll(it) }
        }
        db.collection("payments").addSnapshotListener { value, _ ->
            payments.clear()
            value?.toObjects(Payment::class.java)?.let { payments.addAll(it) }
        }
        db.collection("teachers").addSnapshotListener { value, _ ->
            teachers.clear()
            value?.toObjects(Teacher::class.java)?.let { teachers.addAll(it) }
        }
    }

    if (!isLoggedIn) {
        if (isRegistering) {
            TeacherRegisterScreen(
                onRegisterSuccess = { teacher, password ->
                    auth.createUserWithEmailAndPassword(teacher.email, password)
                        .addOnSuccessListener { authResult ->
                            val uid = authResult.user?.uid ?: ""
                            val teacherWithId = teacher.copy(id = uid)
                            // Save to teachers collection
                            db.collection("teachers").document(uid).set(teacherWithId)
                            // Save to general users collection
                            val userData = hashMapOf(
                                "email" to teacher.email,
                                "name" to teacher.fullName,
                                "role" to "TEACHER"
                            )
                            db.collection("users").document(uid).set(userData)
                            
                            isRegistering = false
                            Toast.makeText(context, "Registration Successful", Toast.LENGTH_SHORT).show()
                        }
                        .addOnFailureListener { e ->
                            Toast.makeText(context, "Error: ${e.message}", Toast.LENGTH_LONG).show()
                        }
                },
                onBackToLogin = { isRegistering = false }
            )
        } else {
            LoginScreen(
                onLoginSuccess = { email, password ->
                    auth.signInWithEmailAndPassword(email, password)
                        .addOnSuccessListener {
                            isLoggedIn = true
                        }
                        .addOnFailureListener { e ->
                            Toast.makeText(context, "Login failed: ${e.message}", Toast.LENGTH_SHORT).show()
                        }
                },
                onNavigateToRegister = { isRegistering = true }
            )
        }
    } else {
        val currentParentAccount = parentAccounts.find { it.email == loggedInUserEmail }
        val currentParentStudent = students.find { it.id == currentParentAccount?.studentId }

        val navigationItems = remember(userRole) {
            mutableListOf<Screen>(Screen.Dashboard).apply {
                if (userRole == UserRole.TEACHER) {
                    add(Screen.Students)
                }
                addAll(listOf(
                    Screen.Progress,
                    Screen.Schedule,
                    Screen.Rewards,
                    Screen.Notifications,
                    Screen.Payment
                ))
            }
        }

        ModalNavigationDrawer(
            drawerState = drawerState,
            drawerContent = {
                ModalDrawerSheet {
                    Spacer(Modifier.height(12.dp))
                    Text(
                        "Cyrel Care Menu",
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.titleLarge
                    )
                    HorizontalDivider(Modifier.padding(vertical = 8.dp))
                    
                    if (userRole == UserRole.PARENT) {
                        Text(
                            "Logged in as: ${currentParentAccount?.name ?: "Parent"}",
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        HorizontalDivider(Modifier.padding(vertical = 8.dp))
                    }

                    navigationItems.forEach { screen ->
                        NavigationDrawerItem(
                            icon = { Icon(screen.icon, contentDescription = null) },
                            label = { Text(screen.title) },
                            selected = currentScreen == screen,
                            onClick = {
                                currentScreen = screen
                                scope.launch { drawerState.close() }
                            },
                            modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                        )
                    }
                    Spacer(Modifier.weight(1f))
                    
                    NavigationDrawerItem(
                        icon = { Icon(Icons.AutoMirrored.Filled.ExitToApp, contentDescription = null) },
                        label = { Text("Logout") },
                        selected = false,
                        onClick = {
                            auth.signOut()
                            isLoggedIn = false
                            currentScreen = Screen.Dashboard
                            scope.launch { drawerState.close() }
                        },
                        modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                    )
                    Spacer(Modifier.height(12.dp))
                }
            }
        ) {
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = { Text("Cyrel Care", color = Color(0xFFF2E8E8)) },
                        actions = {
                            IconButton(onClick = { scope.launch { drawerState.open() } }) {
                                Icon(Icons.Default.Menu, contentDescription = "Menu", tint = Color(0xFFF2E8E8))
                            }
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = Color(0xFF2D1E17)
                        )
                    )
                }
            ) { innerPadding ->
                Surface(modifier = Modifier.padding(innerPadding)) {
                    if (userRole == UserRole.PARENT) {
                        val studentId = currentParentStudent?.id ?: ""
                        when (currentScreen) {
                            is Screen.Dashboard -> DashboardScreen(
                                studentName = currentParentStudent?.name ?: "Guest",
                                parentAccount = currentParentAccount,
                                onUpdatePassword = { newPassword ->
                                    // Update password logic would need to re-auth or use Firebase Auth updatePassword
                                    Toast.makeText(context, "Please use Auth settings to change password", Toast.LENGTH_LONG).show()
                                }
                            )
                            is Screen.Progress -> ProgressTrackerScreen(progressList.filter { it.studentId == studentId })
                            is Screen.Schedule -> ScheduleScreen(schedules.filter { it.studentId == studentId }, events)
                            is Screen.Rewards -> RewardsScreen(rewards.filter { it.studentId == studentId })
                            is Screen.Notifications -> NotificationsScreen(notifications.filter { it.studentId == studentId || it.studentId == null })
                            is Screen.Payment -> PaymentTrackerScreen("0", payments.filter { it.studentId == studentId })
                            else -> DashboardScreen(
                                studentName = "Guest",
                                parentAccount = null,
                                onUpdatePassword = {}
                            )
                        }
                    } else {
                        when (currentScreen) {
                            is Screen.Dashboard -> TeacherDashboardScreen { currentScreen = it }
                            is Screen.Students -> TeacherStudentManagementScreen(students) { student -> 
                                val id = UUID.randomUUID().toString()
                                val newStudent = student.copy(id = id)
                                
                                // 1. Save student details
                                db.collection("students").document(id).set(newStudent)
                                
                                // 2. Create/Update Parent Account mapping
                                db.collection("parentAccounts").document(newStudent.parentEmail)
                                    .set(ParentAccount(
                                        email = newStudent.parentEmail,
                                        name = newStudent.parentName,
                                        studentId = id
                                    ))
                                
                                // 3. Pre-register the Parent in the 'users' collection for role identification
                                // We use the email as a placeholder ID or just ensure a record exists
                                // Note: In a real flow, the parent would complete Auth registration separately.
                                val parentUserData = hashMapOf(
                                    "email" to newStudent.parentEmail,
                                    "name" to newStudent.parentName,
                                    "role" to "PARENT"
                                )
                                // We don't have the parent's UID yet, so we can use email as document ID 
                                // and update it to UID once they actually register via Firebase Auth.
                                db.collection("users").document(newStudent.parentEmail).set(parentUserData)
                                
                                Toast.makeText(context, "Student & Parent Record Created", Toast.LENGTH_SHORT).show()
                            }
                            is Screen.Progress -> TeacherProgressInputScreen(students) { progress ->
                                val id = UUID.randomUUID().toString()
                                db.collection("progress").document(id).set(progress.copy(id = id))
                            }
                            is Screen.Schedule -> TeacherScheduleScreen(
                                students = students,
                                onAddSchedule = { schedule ->
                                    val id = UUID.randomUUID().toString()
                                    db.collection("schedules").document(id).set(schedule.copy(id = id))
                                },
                                onAddEvent = { event ->
                                    val id = UUID.randomUUID().toString()
                                    db.collection("events").document(id).set(event.copy(id = id))
                                }
                            )
                            is Screen.Rewards -> TeacherRewardsScreen(students) { reward ->
                                val id = UUID.randomUUID().toString()
                                db.collection("rewards").document(id).set(reward.copy(id = id))
                            }
                            is Screen.Notifications -> TeacherNotificationsScreen(students) { notification ->
                                val id = UUID.randomUUID().toString()
                                db.collection("notifications").document(id).set(notification.copy(id = id))
                            }
                            is Screen.Payment -> TeacherPaymentScreen(students) { payment ->
                                val id = UUID.randomUUID().toString()
                                db.collection("payments").document(id).set(payment.copy(id = id))
                            }
                            else -> TeacherDashboardScreen { currentScreen = it }
                        }
                    }
                }
            }
        }
    }
}
