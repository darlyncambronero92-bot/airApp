package com.example.airapp.ui.viewmodel

import com.example.airapp.data.local.entity.CustomerEntity

data class CustomerUiState(
    val customers: List<CustomerEntity> = emptyList(),
    val showInactive: Boolean = false,
    val isDialogOpen: Boolean = false,
    val editingCustomer: CustomerEntity? = null,
    val nameInput: String = "",
    val phoneInput: String = "",
    val emailInput: String = "",
    val addressInput: String = "",
    val formError: String? = null
)