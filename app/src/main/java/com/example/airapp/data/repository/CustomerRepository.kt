package com.example.airapp.data.repository

import com.example.airapp.data.local.dao.CustomerDao
import com.example.airapp.data.local.entity.CustomerEntity

class CustomerRepository(private val customerDao: CustomerDao) {
    suspend fun insert(customer: CustomerEntity) {
        customerDao.insert(customer)
    }

    suspend fun update(customer: CustomerEntity) {
        customerDao.update(customer)
    }

    suspend fun delete(customer: CustomerEntity) {
        customerDao.delete(customer)
    }

    suspend fun getAllCustomers(): List<CustomerEntity> {
        return customerDao.getAll()
    }

    suspend fun getActiveCustomers(): List<CustomerEntity> {
        return customerDao.getActive()
    }

    suspend fun getInactiveCustomers(): List<CustomerEntity> {
        return customerDao.getInactive()
    }

    suspend fun deactivateCustomer(customerId: Long) {
        customerDao.deactivate(customerId)
    }

    suspend fun reactivateCustomer(customerId: Long) {
        customerDao.reactivate(customerId)
    }
}
