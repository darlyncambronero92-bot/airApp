package com.example.airapp.data.local.entity

import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "service_ticket_details")
data class ServiceTicketDetailEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val headerId: Long,
    val itemName: String,
    val quantity: Int,
    val price: Double
)