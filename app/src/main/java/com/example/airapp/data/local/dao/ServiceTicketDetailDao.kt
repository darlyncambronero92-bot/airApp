package com.example.airapp.data.local.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.Query
import androidx.room3.Update
import com.example.airapp.data.local.entity.ServiceTicketDetailEntity

@Dao
interface ServiceTicketDetailDao {
    @Insert
    suspend fun insert(detail: ServiceTicketDetailEntity)

    @Update
    suspend fun update(detail: ServiceTicketDetailEntity)

    @Delete
    suspend fun delete(detail: ServiceTicketDetailEntity)

    @Query("SELECT * FROM service_ticket_details WHERE headerId = :headerId")
    suspend fun getByHeaderId(headerId: Long): List<ServiceTicketDetailEntity>
}