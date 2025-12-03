package com.example.smartlist.presentation.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.smartlist.data.local.entity.ShoppingListEntity
import com.example.smartlist.data.repository.ShoppingItemRepository
import com.example.smartlist.data.repository.ShoppingListRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ShoppingListViewModel @Inject constructor(
    private val listRepository: ShoppingListRepository,
    private val itemRepository: ShoppingItemRepository
) : ViewModel() {

    private val _lists = MutableStateFlow<List<ShoppingListEntity>>(emptyList())
    val lists: StateFlow<List<ShoppingListEntity>> = _lists.asStateFlow()

    private val _uiEvent = MutableSharedFlow<String>()
    val uiEvent = _uiEvent.asSharedFlow()

    init {
        loadLists()
    }

    private fun loadLists() {
        viewModelScope.launch {
            listRepository.getAllLists().collect { _lists.value = it }
        }
    }

    fun addList(name: String) {
        viewModelScope.launch {
            val cleanName = name.trim()
            if (cleanName.isEmpty()) {
                _uiEvent.emit("O nome da lista não pode ser vazio")
                return@launch
            }

            if (listRepository.nameExists(cleanName)) {
                _uiEvent.emit("Já existe uma lista com esse nome")
                return@launch
            }

            listRepository.insertList(ShoppingListEntity(name = cleanName))
            _uiEvent.emit("Lista criada com sucesso")
        }
    }

    fun deleteList(list: ShoppingListEntity) {
        viewModelScope.launch {
            listRepository.deleteList(list)
            _uiEvent.emit("Lista excluída com sucesso")
        }
    }

    fun updateListName(listId: Long, newName: String) {
        viewModelScope.launch {
            val cleanName = newName.trim()
            if (cleanName.isEmpty()) {
                _uiEvent.emit("O nome da lista não pode ser vazio")
                return@launch
            }

            if (listRepository.nameExists(cleanName)) {
                _uiEvent.emit("Já existe uma lista com esse nome")
                return@launch
            }

            val currentList = _lists.value.find { it.id == listId } ?: return@launch
            val updatedList = currentList.copy(name = cleanName)
            listRepository.updateList(updatedList)
            _uiEvent.emit("Nome da lista atualizado com sucesso")
        }
    }

    fun duplicateList(original: ShoppingListEntity) {
        viewModelScope.launch {
            try {
                // Gera um nome novo que não conflita com listas existentes
                val newName = generateSequence(1) { it + 1 }
                    .map { suffix -> "${original.name} (Cópia${if (suffix > 1) " $suffix" else ""})" }
                    .first { !listRepository.nameExists(it) }

                // Insere a nova lista e pega o ID retornado
                val newListId = listRepository.insertListAndReturnId(
                    ShoppingListEntity(
                        name = newName,
                        createdAt = System.currentTimeMillis()
                    )
                )

                // Duplica os itens da lista original
                val originalItems = itemRepository.getItemsOnceByListId(original.id)
                originalItems.forEach { item ->
                    itemRepository.insertItem(
                        item.copy(
                            id = 0,
                            listId = newListId,
                            createdAt = System.currentTimeMillis()
                        )
                    )
                }

                _uiEvent.emit("Lista e itens duplicados com sucesso")

            } catch (e: Exception) {
                e.printStackTrace()
                _uiEvent.emit("Erro ao duplicar a lista: ${e.message}")
            }
        }
    }
}
