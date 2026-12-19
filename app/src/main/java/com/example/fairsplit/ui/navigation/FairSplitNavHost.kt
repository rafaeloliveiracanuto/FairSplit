package com.example.fairsplit.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.fairsplit.ui.expenses.AddExpenseScreen
import com.example.fairsplit.ui.menu.MainMenuScreen
import com.example.fairsplit.ui.people.RegisterPersonScreen
import com.example.fairsplit.ui.split.SplitBillScreen

private enum class Destination { MainMenu, RegisterPerson, AddExpense, SplitBill }

@Composable
fun FairSplitNavHost(navController: NavHostController = rememberNavController()) {
    val navigateTo = { destination: Destination -> navController.navigate(destination.name) }
    val navigateBack: () -> Unit = { navController.navigateUp() }

    NavHost(navController = navController, startDestination = Destination.MainMenu.name) {
        composable(Destination.MainMenu.name) {
            MainMenuScreen(
                onRegisterPeople = { navigateTo(Destination.RegisterPerson) },
                onAddExpenses = { navigateTo(Destination.AddExpense) },
                onSplitBill = { navigateTo(Destination.SplitBill) },
            )
        }
        composable(Destination.RegisterPerson.name) { RegisterPersonScreen(onBack = navigateBack) }
        composable(Destination.AddExpense.name) { AddExpenseScreen(onBack = navigateBack) }
        composable(Destination.SplitBill.name) { SplitBillScreen(onBack = navigateBack) }
    }
}
