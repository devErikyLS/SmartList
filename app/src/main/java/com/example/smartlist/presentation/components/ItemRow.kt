package com.example.smartlist.presentation.components

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import com.example.smartlist.data.local.entity.ShoppingItemEntity

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ItemRow(
    item: ShoppingItemEntity,
    onToggleChecked: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showMenu by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp, horizontal = 8.dp)
            .combinedClickable(
                onClick = onToggleChecked,
                onLongClick = { showMenu = true }
            )
            .animateContentSize(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (item.isChecked)
                Color(0xFFF5E9D3)   // tom suave, sem poluir
            else
                Color.White
        ),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(
            width = 1.dp,
            color = Color(0xFFC76733).copy(alpha = 0.1f)
        )
    ) {
        Box {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = item.name,
                        color = if (item.isChecked)
                            Color.Gray
                        else
                            Color(0xFFC76733),
                        fontSize = 16.sp,
                        fontWeight = if (item.isChecked) FontWeight.Normal else FontWeight.SemiBold,
                        textDecoration = TextDecoration.None
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "Qtd: ${item.quantity}",
                        color = Color(0xFF8B6F47),
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium
                    )
                }

                // Checkbox customizado
                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .offset(x = 8.dp)
                        .background(
                            color = if (item.isChecked)
                                Color(0xFFF47E3E)
                            else
                                Color.Transparent,
                            shape = RoundedCornerShape(8.dp)
                        )
                        .border(
                            width = 2.dp,
                            color = if (item.isChecked)
                                Color(0xFFF47E3E)
                            else
                                Color(0xFFC76733),
                            shape = RoundedCornerShape(8.dp)
                        )
                        .clickable { onToggleChecked() },
                    contentAlignment = Alignment.Center
                ) {
                    if (item.isChecked) {
                        Text(
                            text = "✓",
                            color = Color.White,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            // Botão de menu (três pontos)
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(2.dp)
                    .size(22.dp)
                    .background(
                        color = Color(0xFFF47E3E).copy(alpha = 0.1f),
                        shape = RoundedCornerShape(6.dp)
                    )
                    .clickable { showMenu = true },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "⋮",
                    color = Color(0xFFC76733),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            DropdownMenu(
                expanded = showMenu,
                onDismissRequest = { showMenu = false },
                modifier = Modifier
                    .background(
                        color = Color.White,
                        shape = RoundedCornerShape(12.dp)
                    )
                    .border(
                        width = 1.dp,
                        color = Color(0xFFC76733).copy(alpha = 0.1f),
                        shape = RoundedCornerShape(12.dp)
                    )
            ) {
                DropdownMenuItem(
                    text = {
                        Text(
                            "Editar",
                            color = Color(0xFFC76733),
                            fontWeight = FontWeight.Medium
                        )
                    },
                    onClick = {
                        showMenu = false
                        onEdit()
                    },
                    modifier = Modifier.background(
                        color = Color.Transparent
                    )
                )

                DropdownMenuItem(
                    text = {
                        Text(
                            "Excluir",
                            color = Color(0xFFD32F2F),
                            fontWeight = FontWeight.Medium
                        )
                    },
                    onClick = {
                        showMenu = false
                        onDelete()
                    },
                    modifier = Modifier.background(
                        color = Color.Transparent
                    )
                )
            }
        }
    }
}
