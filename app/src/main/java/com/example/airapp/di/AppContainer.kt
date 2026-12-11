package com.example.airapp.di

import android.content.Context
import com.example.airapp.data.local.database.DatabaseProvider
import com.example.airapp.data.repository.CustomerRepository
import com.example.airapp.data.repository.ServiceTicketDetailRepository
import com.example.airapp.data.repository.ServiceTicketHeaderRepository
import com.example.airapp.data.repository.UserRepository

class AppContainer(context: Context) {
    private val database = DatabaseProvider.getDatabase(context)
    val userRepository = UserRepository(userDao = database.userDao())
    val customerRepository = CustomerRepository(customerDao = database.customerDao())
    val serviceTicketHeaderRepository =
        ServiceTicketHeaderRepository(
            serviceTicketHeaderDao = database.serviceTicketHeaderDao()
        )

    val serviceTicketDetailRepository =
        ServiceTicketDetailRepository(
            serviceTicketDetailDao = database.serviceTicketDetailDao()
        )
}