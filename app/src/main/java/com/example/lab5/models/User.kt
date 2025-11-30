package com.example.lab5.models

data class User(
    val id: String,
    val name: String,
    val email: String,
    val membershipType: String,
    val membershipExpiry: String,
    val profileImage: String? = null
)