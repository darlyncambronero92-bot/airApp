package com.example.airapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.airapp.data.local.entity.CustomerEntity
import com.example.airapp.data.repository.CustomerRepository
import com.example.airapp.ui.viewmodel.CustomerUiState
import com.example.airapp.ui.viewmodel.CustomerViewModel
import com.example.airapp.ui.viewmodel.CustomerViewModelFactory

@Composable
fun CustomerRoute(
    modifier: Modifier = Modifier,
    customerRepository: CustomerRepository,
    userName: String,
    userRole: String,
    onLogout: () -> Unit
) {
    val viewModel: CustomerViewModel = viewModel(factory = CustomerViewModelFactory(customerRepository))
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    CustomerScreen(
        modifier = modifier,
        uiState = uiState,
        userName = userName,
        userRole = userRole,
        onLogout = onLogout,
        onShowInactiveChange = { viewModel.toggleShowInactive(it) },
        onCreateClick = { viewModel.openCreateDialog() },
        onEditClick = { viewModel.openEditDialog(it) },
        onToggleActiveClick = { viewModel.toggleCustomerActive(it) },
        onDeleteClick = { viewModel.deleteCustomer(it) },
        onDismissDialog = { viewModel.closeDialog() },
        onNameChange = { viewModel.onNameChange(it) },
        onPhoneChange = { viewModel.onPhoneChange(it) },
        onEmailChange = { viewModel.onEmailChange(it) },
        onAddressChange = { viewModel.onAddressChange(it) },
        onSaveClick = { viewModel.saveCustomer() }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomerScreen(
    modifier: Modifier = Modifier,
    uiState: CustomerUiState,
    userName: String,
    userRole: String,
    onLogout: () -> Unit,
    onShowInactiveChange: (Boolean) -> Unit,
    onCreateClick: () -> Unit,
    onEditClick: (CustomerEntity) -> Unit,
    onToggleActiveClick: (CustomerEntity) -> Unit,
    onDeleteClick: (CustomerEntity) -> Unit,
    onDismissDialog: () -> Unit,
    onNameChange: (String) -> Unit,
    onPhoneChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onAddressChange: (String) -> Unit,
    onSaveClick: () -> Unit
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(text = "Gestión de Clientes")
                        Text(
                            text = "$userName ($userRole)",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                actions = {
                    TextButton(onClick = onLogout) {
                        Text(text = "Salir")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onCreateClick) {
                Text(text = "+", style = MaterialTheme.typography.titleLarge)
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Mostrar inactivos",
                    style = MaterialTheme.typography.bodyMedium
                )
                Switch(
                    checked = uiState.showInactive,
                    onCheckedChange = onShowInactiveChange
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(uiState.customers) { customer ->
                    CustomerCard(
                        customer = customer,
                        onEditClick = { onEditClick(customer) },
                        onToggleActiveClick = { onToggleActiveClick(customer) },
                        onDeleteClick = { onDeleteClick(customer) }
                    )
                }
            }
        }

        if (uiState.isDialogOpen) {
            AlertDialog(
                onDismissRequest = onDismissDialog,
                title = {
                    Text(text = if (uiState.editingCustomer == null) "Nuevo Cliente" else "Editar Cliente")
                },
                text = {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedTextField(
                            value = uiState.nameInput,
                            onValueChange = onNameChange,
                            label = { Text("Nombre") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true
                        )
                        OutlinedTextField(
                            value = uiState.phoneInput,
                            onValueChange = onPhoneChange,
                            label = { Text("Teléfono") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true
                        )
                        OutlinedTextField(
                            value = uiState.emailInput,
                            onValueChange = onEmailChange,
                            label = { Text("Correo") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true
                        )
                        OutlinedTextField(
                            value = uiState.addressInput,
                            onValueChange = onAddressChange,
                            label = { Text("Dirección") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true
                        )
                        if (uiState.formError != null) {
                            Text(
                                text = uiState.formError!!,
                                color = MaterialTheme.colorScheme.error,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                },
                confirmButton = {
                    Button(onClick = onSaveClick) {
                        Text("Guardar")
                    }
                },
                dismissButton = {
                    TextButton(onClick = onDismissDialog) {
                        Text("Cancelar")
                    }
                }
            )
        }
    }
}

@Composable
fun CustomerCard(
    customer: CustomerEntity,
    onEditClick: () -> Unit,
    onToggleActiveClick: () -> Unit,
    onDeleteClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = customer.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = if (customer.isActive) "Activo" else "Inactivo",
                    style = MaterialTheme.typography.bodySmall,
                    color = if (customer.isActive) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error,
                    fontWeight = FontWeight.SemiBold
                )
            }
            Text(text = "Teléfono: ${customer.phone}", style = MaterialTheme.typography.bodyMedium)
            Text(text = "Correo: ${customer.email}", style = MaterialTheme.typography.bodyMedium)
            Text(text = "Dirección: ${customer.address}", style = MaterialTheme.typography.bodyMedium)

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(onClick = onEditClick) {
                    Text("Editar")
                }
                Spacer(modifier = Modifier.width(8.dp))
                TextButton(onClick = onToggleActiveClick) {
                    Text(if (customer.isActive) "Desactivar" else "Reactivar")
                }
                Spacer(modifier = Modifier.width(8.dp))
                TextButton(onClick = onDeleteClick) {
                    Text("Eliminar", color = MaterialTheme.colorScheme.error)
                }
            }
        }
    }
}
