package com.example.airapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import com.example.airapp.data.repository.CustomerRepository
import kotlin.reflect.KClass

class CustomerViewModelFactory(private val customerRepository: CustomerRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: KClass<T>, extras: CreationExtras): T {
        if (modelClass == CustomerViewModel::class) {
            @Suppress("UNCHECKED_CAST")
            return CustomerViewModel(customerRepository) as T
        }
        throw IllegalArgumentException("Clase ViewModel desconocida")
    }
}