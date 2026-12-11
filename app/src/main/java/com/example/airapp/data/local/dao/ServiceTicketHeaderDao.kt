package com.example.airapp.data.local.dao

import androidx.room3.Dao
import androidx.room3.Insert
import androidx.room3.Query
import androidx.room3.Update
import com.example.airapp.data.local.entity.ServiceTicketHeaderEntity

@Dao
interface ServiceTicketHeaderDao {
    @Insert
    suspend fun insert(ticket: ServiceTicketHeaderEntity)

    @Update
    suspend fun update(ticket: ServiceTicketHeaderEntity)

    @Query(value = "SELECT * FROM service_ticket_headers ORDER BY createdAt DESC")
    suspend fun getAll(): List<ServiceTicketHeaderEntity>

    @Query(value = "SELECT * FROM service_ticket_headers WHERE id = :ticketId")
    suspend fun getById(ticketId: Long): ServiceTicketHeaderEntity?

    @Query(
        value = "SELECT * FROM service_ticket_headers " +
                "WHERE assignedTechnicianId = :technicianId " +
                "ORDER BY createdAt DESC"
    )
    suspend fun getByTechnician(
        technicianId: Long
    ): List<ServiceTicketHeaderEntity>
}