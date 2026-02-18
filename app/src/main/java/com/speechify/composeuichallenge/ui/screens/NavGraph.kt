package com.speechify.composeuichallenge.ui.screens

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

@Composable
fun NavGraph(navController: NavController) {
    NavHost(navController = navController, startDestination ="search") {
        composable("search") {
            SearchScreen(onBookClicked = { id ->
                navController.navigate("details/$id")
            })
        }

        composable("details/{id}") { backStackEntry ->
            DetailsScreen()
        }
    }
}