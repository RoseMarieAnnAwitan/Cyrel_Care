package com.example.cyrelcare.model

import com.google.firebase.Timestamp

data class Teacher(
    val id: String = "",
    val fullName: String = "",
    val teacherId: String = "",
    val email: String = "",
    val department: String = "",
    val profileImageUrl: String? = null
)

data class Student(
    val id: String = "",
    val name: String = "",
    val parentEmail: String = "",
    val parentName: String = "",
    val grade: String = "",
    val dateOfBirth: String = "",
    val gender: String = "",
    val address: String = "",
    val contactNumber: String = ""
)

data class ParentAccount(
    val email: String = "",
    val name: String = "",
    val studentId: String = "",
    val password: String = "123456", // Default temporary password
    val mustChangePassword: Boolean = true
)

data class Progress(
    val id: String = "",
    val studentId: String = "",
    val week: String = "",
    val reading: Int = 0, // 1-5 stars
    val writing: Int = 0,
    val behavior: Int = 0,
    val teacherComment: String = "",
    val timestamp: Timestamp = Timestamp.now()
)

data class Schedule(
    val id: String = "",
    val studentId: String = "",
    val day: String = "",
    val time: String = "",
    val subject: String = ""
)

data class Event(
    val id: String = "",
    val name: String = "",
    val date: String = "",
    val description: String = "",
    val location: String = ""
)

data class Reward(
    val id: String = "",
    val studentId: String = "",
    val name: String = "",
    val description: String = "",
    val icon: String = "",
    val timestamp: Timestamp = Timestamp.now()
)

data class Notification(
    val id: String = "",
    val studentId: String? = null, // null if school-wide
    val title: String = "",
    val message: String = "",
    val date: String = "",
    val timestamp: Timestamp = Timestamp.now()
)

data class Payment(
    val id: String = "",
    val studentId: String = "",
    val date: String = "",
    val amount: String = "",
    val status: String = "Pending", // Pending, Paid
    val description: String = ""
)
