package com.example.mvvm.data.model

data class Bill(
    val billType: String,
    val customerName: String,
    val amount: Double,
    val paymentStatus: String
)
