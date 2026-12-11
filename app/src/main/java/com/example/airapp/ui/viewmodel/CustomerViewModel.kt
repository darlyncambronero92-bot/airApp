package com.example.airapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.airapp.data.local.entity.CustomerEntity
import com.example.airapp.data.repository.CustomerRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class CustomerViewModel(private val customerRepository: CustomerRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(CustomerUiState())
    val uiState: StateFlow<CustomerUiState> = _uiState.asStateFlow()

    init {
        loadCustomers()
    }

    fun loadCustomers() {
        viewModelScope.launch {
            val customers = withContext(Dispatchers.IO) {
                if (_uiState.value.showInactive) {
                    customerRepository.getAllCustomers()
                } else {
                    customerRepository.getActiveCustomers()
                }
            }
            _uiState.update { it.copy(customers = customers) }
        }
    }

    fun toggleShowInactive(show: Boolean) {
        _uiState.update { it.copy(showInactive = show) }
        loadCustomers()
    }

    fun openCreateDialog() {
        _uiState.update {
            it.copy(
                isDialogOpen = true,
                editingCustomer = null,
                nameInput = "",
                phoneInput = "",
                emailInput = "",
                addressInput = "",
                formError = null
            )
        }
    }

    fun openEditDialog(customer: CustomerEntity) {
        _uiState.update {
            it.copy(
                isDialogOpen = true,
                editingCustomer = customer,
                nameInput = customer.name,
                phoneInput = customer.phone,
                emailInput = customer.email,
                addressInput = customer.address,
                formError = null
            )
        }
    }

    fun closeDialog() {
        _uiState.update {
            it.copy(
                isDialogOpen = false,
                editingCustomer = null,
                formError = null
            )
        }
    }

    fun onNameChange(value: String) {
        _uiState.update { it.copy(nameInput = value) }
    }

    fun onPhoneChange(value: String) {
        _uiState.update { it.copy(phoneInput = value) }
    }

    fun onEmailChange(value: String) {
        _uiState.update { it.copy(emailInput = value) }
    }

    fun onAddressChange(value: String) {
        _uiState.update { it.copy(addressInput = value) }
    }

    fun saveCustomer() {
        val state = _uiState.value
        if (state.nameInput.isBlank() || state.phoneInput.isBlank() || state.emailInput.isBlank() || state.addressInput.isBlank()) {
            _uiState.update { it.copy(formError = "Todos los campos son obligatorios") }
            return
        }

        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                val editing = state.editingCustomer
                if (editing == null) {
                    val newCustomer = CustomerEntity(
                        name = state.nameInput.trim(),
                        phone = state.phoneInput.trim(),
                        email = state.emailInput.trim(),
                        address = state.addressInput.trim(),
                        isActive = true
                    )
                    customerRepository.insert(newCustomer)
                } else {
                    val updatedCustomer = editing.copy(
                        name = state.nameInput.trim(),
                        phone = state.phoneInput.trim(),
                        email = state.emailInput.trim(),
                        address = state.addressInput.trim()
                    )
                    customerRepository.update(updatedCustomer)
                }
            }
            closeDialog()
            loadCustomers()
        }
    }

    fun toggleCustomerActive(customer: CustomerEntity) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                if (customer.isActive) {
                    customerRepository.deactivateCustomer(customer.id)
                } else {
                    customerRepository.reactivateCustomer(customer.id)
                }
            }
            loadCustomers()
        }
    }

    fun deleteCustomer(customer: CustomerEntity) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                customerRepository.delete(customer)
            }
            loadCustomers()
        }
    }
}
