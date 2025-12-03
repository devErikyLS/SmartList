package com.example.smartlist.presentation.item

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.smartlist.data.local.entity.ShoppingItemEntity
import com.example.smartlist.data.repository.ShoppingItemRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ShoppingItemViewModel @Inject constructor(
    private val repository: ShoppingItemRepository
) : ViewModel() {

    private val _items = MutableStateFlow<List<ShoppingItemEntity>>(emptyList())
    val items: StateFlow<List<ShoppingItemEntity>> = _items.asStateFlow()

    private val _uiEvent = MutableSharedFlow<String>()
    val uiEvent = _uiEvent.asSharedFlow()

    private var currentListId: Long? = null

    fun loadItems(listId: Long) {
        if (currentListId == listId) return
        currentListId = listId

        viewModelScope.launch {
            repository.getItemsByListId(listId).collect { _items.value = it }
        }
    }

    fun addItem(listId: Long, name: String, quantity: Int = 1) {
        viewModelScope.launch {
            val cleanName = name.trim()

            if (cleanName.isEmpty()) {
                _uiEvent.emit("O nome do item não pode ser vazio")
                return@launch
            }

            if (quantity !in 1..99) {
                _uiEvent.emit("A quantidade deve ser entre 1 e 99")
                return@launch
            }

            if (repository.nameExistsInList(listId, cleanName)) {
                _uiEvent.emit("Já existe um item com esse nome nesta lista")
                return@launch
            }

            repository.insertItem(
                ShoppingItemEntity(
                    listId = listId,
                    name = cleanName,
                    quantity = quantity
                )
            )
            _uiEvent.emit("Item adicionado com sucesso")
        }
    }

    fun updateItem(itemId: Long, newName: String, newQuantity: Int) {
        viewModelScope.launch {
            val currentItem = _items.value.find { it.id == itemId } ?: return@launch
            val cleanName = newName.trim()

            if (cleanName.isEmpty()) {
                _uiEvent.emit("O nome do item não pode ser vazio")
                return@launch
            }

            val nameChanged = !cleanName.equals(currentItem.name, ignoreCase = true)
            if (nameChanged && repository.nameExistsInList(currentItem.listId, cleanName)) {
                _uiEvent.emit("Já existe um item com esse nome nesta lista")
                return@launch
            }

            val updated = currentItem.copy(
                name = cleanName,
                quantity = newQuantity.coerceIn(1, 99)
            )
            repository.updateItem(updated)
            _uiEvent.emit("Item atualizado com sucesso")
        }
    }

    fun deleteItem(item: ShoppingItemEntity) {
        viewModelScope.launch {
            repository.deleteItem(item)
            _uiEvent.emit("Item removido")
        }
    }

    fun toggleChecked(item: ShoppingItemEntity) {
        viewModelScope.launch {
            repository.updateItem(item.copy(isChecked = !item.isChecked))
        }
    }

    // DESMARCAR TODOS OS ITENS
    fun uncheckAll() {
        val listId = currentListId ?: return

        viewModelScope.launch {
            val current = _items.value

            // Nenhum item marcado? Evita trabalho desnecessário
            if (current.none { it.isChecked }) {
                _uiEvent.emit("Nenhum item está marcado")
                return@launch
            }

            // Atualiza todos para isChecked = false
            current.forEach { item ->
                if (item.isChecked) {
                    repository.updateItem(item.copy(isChecked = false))
                }
            }

            _uiEvent.emit("Todos os itens foram desmarcados")
        }
    }
}
