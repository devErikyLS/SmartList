package com.example.smartlist.presentation.item

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.smartlist.data.local.entity.ShoppingItemEntity
import com.example.smartlist.presentation.components.EmptyState
import com.example.smartlist.presentation.components.ItemRow
import com.example.smartlist.presentation.navigation.ModernTopAppBar

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun ShoppingItemScreen(
    viewModel: ShoppingItemViewModel,
    listId: Long,
    listName: String,
    onNavigateUp: () -> Unit
) {
    val items by viewModel.items.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    // --- estados do diálogo ---
    var showDialog by remember { mutableStateOf(false) }
    var name by remember { mutableStateOf("") }
    var quantityText by remember { mutableStateOf("1") }
    var editingItem by remember { mutableStateOf<ShoppingItemEntity?>(null) }

    LaunchedEffect(listId) { viewModel.loadItems(listId) }

    // mensagens de UI (snackbar customizado)
    LaunchedEffect(Unit) {
        viewModel.uiEvent.collect { message ->
            snackbarHostState.showSnackbar(
                message = message,
                duration = SnackbarDuration.Short
            )
        }
    }

    Scaffold(
        snackbarHost = {
            SnackbarHost(
                hostState = snackbarHostState,
                snackbar = { snackbarData ->
                    Card(
                        modifier = Modifier
                            .padding(16.dp)
                            .fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFFC76733)
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = snackbarData.visuals.message,
                            color = Color.White,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
            )
        },
        topBar = {
            ModernTopAppBar(
                title = listName,
                showBackButton = true,
                onBackClick = onNavigateUp,
                onUncheckAll = { viewModel.uncheckAll() }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    // Novo item
                    editingItem = null
                    name = ""
                    quantityText = "1"
                    showDialog = true
                },
                modifier = Modifier.size(64.dp),
                containerColor = Color(0xFFF47E3E),
                contentColor = Color.White,
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(
                    Icons.Default.Add,
                    contentDescription = "Adicionar item",
                    modifier = Modifier.size(28.dp)
                )
            }
        },
        containerColor = Color.Transparent
    ) { padding ->
        // Fundo gradiente
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFFFDF1E0),
                            Color.White
                        )
                    )
                )
                .padding(padding)
        ) {
            if (items.isEmpty()) {
                EmptyState("Nenhum item. Toque em + para adicionar.")
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(
                        items = items,
                        key = { it.id }
                    ) { item ->
                        ItemRow(
                            item = item,
                            onToggleChecked = { viewModel.toggleChecked(item) },
                            onEdit = {
                                editingItem = item
                                name = item.name
                                quantityText = item.quantity.toString()
                                showDialog = true
                            },
                            onDelete = { viewModel.deleteItem(item) },
                            modifier = Modifier.animateItemPlacement()
                        )
                    }
                }
            }

            // --- Diálogo moderno de adicionar/editar ---
            if (showDialog) {
                Dialog(
                    onDismissRequest = { showDialog = false }
                ) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        ),
                        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(24.dp)
                        ) {
                            // Título do diálogo
                            Text(
                                text = if (editingItem == null) "Adicionar Item" else "Editar Item",
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFC76733),
                                modifier = Modifier.padding(bottom = 20.dp)
                            )

                            // Campo nome
                            OutlinedTextField(
                                value = name,
                                onValueChange = { name = it },
                                label = {
                                    Text(
                                        "Nome do item",
                                        color = Color(0xFF8B6F47)
                                    )
                                },
                                modifier = Modifier.fillMaxWidth(),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = Color(0xFFF47E3E),
                                    unfocusedBorderColor = Color(0xFFE8D09C),
                                    focusedLabelColor = Color(0xFFF47E3E),
                                    cursorColor = Color(0xFFF47E3E),

                                    // >>> SOMENTE A COR DO TEXTO ALTERADA <<<
                                    focusedTextColor = Color(0xFF3A2C1A),
                                    unfocusedTextColor = Color(0xFF3A2C1A),

                                    // mantemos fundo padrão
                                    focusedContainerColor = Color.Transparent,
                                    unfocusedContainerColor = Color.Transparent
                                ),
                                shape = RoundedCornerShape(12.dp)
                            )

                            Spacer(modifier = Modifier.height(16.dp))

                            // Campo quantidade
                            OutlinedTextField(
                                value = quantityText,
                                onValueChange = { quantityText = it.filter(Char::isDigit) },
                                label = {
                                    Text(
                                        "Quantidade",
                                        color = Color(0xFF8B6F47)
                                    )
                                },
                                modifier = Modifier.fillMaxWidth(),
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = Color(0xFFF47E3E),
                                    unfocusedBorderColor = Color(0xFFE8D09C),
                                    focusedLabelColor = Color(0xFFF47E3E),
                                    cursorColor = Color(0xFFF47E3E),

                                    // >>> SOMENTE A COR DO TEXTO ALTERADA <<<
                                    focusedTextColor = Color(0xFF3A2C1A),
                                    unfocusedTextColor = Color(0xFF3A2C1A),

                                    // mantemos fundo padrão
                                    focusedContainerColor = Color.Transparent,
                                    unfocusedContainerColor = Color.Transparent
                                ),
                                shape = RoundedCornerShape(12.dp)
                            )

                            Spacer(modifier = Modifier.height(24.dp))

                            // Botões
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                // Botão Cancelar
                                OutlinedButton(
                                    onClick = {
                                        showDialog = false
                                        editingItem = null
                                        name = ""
                                        quantityText = "1"
                                    },
                                    modifier = Modifier.weight(1f),
                                    colors = ButtonDefaults.outlinedButtonColors(
                                        contentColor = Color(0xFF8B6F47)
                                    ),
                                    border = BorderStroke(
                                        width = 1.dp,
                                        color = Color(0xFFE8D09C)
                                    ),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Text(
                                        "Cancelar",
                                        fontWeight = FontWeight.Medium,
                                        modifier = Modifier.padding(vertical = 4.dp)
                                    )
                                }

                                // Botão Salvar
                                Button(
                                    onClick = {
                                        val qty = quantityText.toIntOrNull()?.coerceIn(1, 99) ?: 1
                                        if (name.isNotBlank()) {
                                            editingItem?.let { existing ->
                                                // Editando item existente
                                                viewModel.updateItem(existing.id, name.trim(), qty)
                                            } ?: run {
                                                // Novo item
                                                viewModel.addItem(listId, name.trim(), qty)
                                            }

                                            editingItem = null
                                            name = ""
                                            quantityText = "1"
                                            showDialog = false
                                        }
                                    },
                                    modifier = Modifier.weight(1f),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = Color(0xFFF47E3E),
                                        contentColor = Color.White
                                    ),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Text(
                                        "Salvar",
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(vertical = 4.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
