package com.example.smartlist.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.smartlist.presentation.item.ShoppingItemScreen
import com.example.smartlist.presentation.item.ShoppingItemViewModel
import com.example.smartlist.presentation.list.ShoppingListScreen
import com.example.smartlist.presentation.list.ShoppingListViewModel

@Composable
fun SmartListNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.Lists.route
    ) {

        // Tela de listas
        composable(Routes.Lists.route) {
            val vm: ShoppingListViewModel = hiltViewModel()

            ShoppingListScreen(
                viewModel = vm,
                onOpenList = { listId, listName ->
                    navController.navigate("${Routes.Items.route}/$listId/$listName")
                }
            )
        }

        // Tela de itens
        composable(
            route = "${Routes.Items.route}/{listId}/{listName}",
            arguments = listOf(
                navArgument("listId") { type = NavType.LongType },
                navArgument("listName") { type = NavType.StringType }
            )
        ) { backStackEntry ->

            val vm: ShoppingItemViewModel = hiltViewModel()

            val listId = backStackEntry.arguments?.getLong("listId") ?: 0L
            val listName = backStackEntry.arguments?.getString("listName") ?: ""

            ShoppingItemScreen(
                viewModel = vm,
                listId = listId,
                listName = listName,
                onNavigateUp = { navController.popBackStack() }
            )
        }
    }
}
