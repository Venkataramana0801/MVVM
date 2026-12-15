package com.example.mvvm.data.repository

import com.example.mvvm.data.model.Bill
import kotlinx.coroutines.delay

class BillRepository {

    suspend fun getElectricityBill(): Bill {

        delay(2000)

        return Bill(
            billType = "Electricity",
            customerName = "Venkata Ramana",
            amount = 1500.0,
            paymentStatus = "PENDING"
        )
    }
}