package com.example.smartlist.presentation.list

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.smartlist.presentation.components.EmptyState
import com.example.smartlist.presentation.components.ListCard
import com.example.smartlist.presentation.navigation.ModernTopAppBar
import java.text.SimpleDateFormat
import java.util.*

/**
 * Tela principal de listas de compras
 */
@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun ShoppingListScreen(
    viewModel: ShoppingListViewModel,
    onOpenList: (Long, String) -> Unit
) {
    val lists by viewModel.lists.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    var showDialog by remember { mutableStateOf(false) }
    var editDialog by remember { mutableStateOf(false) }
    var newName by remember { mutableStateOf("") }
    var listToEdit by remember { mutableStateOf<Long?>(null) }

    // Escuta mensagens do ViewModel com snackbar customizado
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
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    newName = ""
                    showDialog = true
                },
                modifier = Modifier.size(64.dp),
                containerColor = Color(0xFFF47E3E),
                contentColor = Color.White,
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(
                    Icons.Filled.Add,
                    contentDescription = "Nova lista",
                    modifier = Modifier.size(28.dp)
                )
            }
        },
        topBar = {
            ModernTopAppBar(
                title = "Minhas Listas",
                showBackButton = false
            )
        },
        containerColor = Color.Transparent
    ) { innerPadding ->
        // Fundo gradiente
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFFFDF1E0),
                            Color(0xFFE8D09C).copy(alpha = 0.3f)
                        )
                    )
                )
                .padding(innerPadding)
        ) {
            if (lists.isEmpty()) {
                EmptyState("Nenhuma lista criada. Toque no + para adicionar.")
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(
                        items = lists,
                        key = { it.id }
                    ) { list ->
                        ListCard(
                            title = list.name,
                            subtitle = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                                .format(Date(list.createdAt)),
                            onClick = { onOpenList(list.id, list.name) },
                            onDuplicate = { viewModel.duplicateList(list) },
                            onEdit = {
                                listToEdit = list.id
                                newName = list.name
                                editDialog = true
                            },
                            onDelete = { viewModel.deleteList(list) },
                            modifier = Modifier.animateItemPlacement()
                        )
                    }
                }
            }

            // Dialog moderno para criar nova lista
            if (showDialog) {
                Dialog(
                    onDismissRequest = {
                        showDialog = false
                        newName = ""
                    }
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
                                text = "Criar Nova Lista",
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFC76733),
                                modifier = Modifier.padding(bottom = 20.dp)
                            )

                            // Campo nome da lista
                            OutlinedTextField(
                                value = newName,
                                onValueChange = { newName = it },
                                label = {
                                    Text(
                                        "Nome da lista",
                                        color = Color(0xFF8B6F47)
                                    )
                                },
                                singleLine = true,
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
                                        newName = ""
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

                                // Botão Criar
                                Button(
                                    onClick = {
                                        if (newName.isNotBlank()) {
                                            viewModel.addList(newName.trim())
                                            newName = ""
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
                                        "Criar",
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(vertical = 4.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Dialog moderno para editar nome da lista
            if (editDialog && listToEdit != null) {
                Dialog(
                    onDismissRequest = {
                        editDialog = false
                        listToEdit = null
                        newName = ""
                    }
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
                                text = "Editar Lista",
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFC76733),
                                modifier = Modifier.padding(bottom = 20.dp)
                            )

                            // Campo novo nome
                            OutlinedTextField(
                                value = newName,
                                onValueChange = { newName = it },
                                label = {
                                    Text(
                                        "Novo nome",
                                        color = Color(0xFF8B6F47)
                                    )
                                },
                                singleLine = true,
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

                            Spacer(modifier = Modifier.height(24.dp))

                            // Botões
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                // Botão Cancelar
                                OutlinedButton(
                                    onClick = {
                                        editDialog = false
                                        listToEdit = null
                                        newName = ""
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
                                        if (newName.isNotBlank()) {
                                            viewModel.updateListName(listToEdit!!, newName.trim())
                                            editDialog = false
                                            newName = ""
                                            listToEdit = null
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