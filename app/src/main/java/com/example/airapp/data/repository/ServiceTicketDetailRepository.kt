package com.example.airapp.data.repository

import com.example.airapp.data.local.dao.ServiceTicketDetailDao
import com.example.airapp.data.local.entity.ServiceTicketDetailEntity

class ServiceTicketDetailRepository(private val serviceTicketDetailDao: ServiceTicketDetailDao) {
    suspend fun insert(detail: ServiceTicketDetailEntity) {
        serviceTicketDetailDao.insert(detail)
    }

    suspend fun update(detail: ServiceTicketDetailEntity) {
        serviceTicketDetailDao.update(detail)
    }

    suspend fun delete(detail: ServiceTicketDetailEntity) {
        serviceTicketDetailDao.delete(detail)
    }

    suspend fun getByHeaderId(headerId: Long): List<ServiceTicketDetailEntity> {
        return serviceTicketDetailDao.getByHeaderId(headerId)
    }
}