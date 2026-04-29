package com.e_ticket.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.e_ticket.presentation.auth.LoginScreen
import com.e_ticket.presentation.auth.OtpVerificationScreen
import com.e_ticket.presentation.auth.WelcomeScreen
import com.e_ticket.presentation.booking.BookingSummaryScreen
import com.e_ticket.presentation.booking.PassengerInfoScreen
import com.e_ticket.presentation.booking.SeatSelectionScreen
import com.e_ticket.presentation.chat.ChatScreen
import com.e_ticket.presentation.home.HomeScreen
import com.e_ticket.presentation.parcel.ParcelScreen
import com.e_ticket.presentation.payment.PaymentProcessingScreen
import com.e_ticket.presentation.payment.PaymentScreen
import com.e_ticket.presentation.payment.PaymentSuccessScreen
import com.e_ticket.presentation.search.SearchTripScreen
import com.e_ticket.presentation.ticket.TicketDetailsScreen
import com.e_ticket.presentation.profile.ProfileScreen
import androidx.navigation.NavType
import androidx.navigation.navArgument

import com.e_ticket.presentation.auth.RegisterScreen

import com.e_ticket.presentation.auth.SplashScreen

import com.e_ticket.presentation.admin.CompanyManagementScreen

@Composable
fun NavGraph(navController: NavHostController) {

    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(navController)
        }
        composable(Screen.Welcome.route) {
            WelcomeScreen(navController)
        }

        composable(Screen.Login.route) {
            LoginScreen(navController)
        }
        composable(Screen.Register.route) {
            RegisterScreen(navController)
        }
        composable(
            route = "otp_verification/{phone}/{verificationId}",
            arguments = listOf(
                navArgument("phone") { type = NavType.StringType },
                navArgument("verificationId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val phone = backStackEntry.arguments?.getString("phone") ?: ""
            val verificationId = backStackEntry.arguments?.getString("verificationId") ?: ""
            OtpVerificationScreen(navController, phone, verificationId)
        }
        composable(Screen.Home.route) {
            HomeScreen(navController)
        }
        composable(Screen.SearchTrip.route) {
            SearchTripScreen(navController)
        }
        composable(Screen.SeatSelection.route) {
            SeatSelectionScreen(navController)
        }
        composable("passenger_info") {
            PassengerInfoScreen(navController)
        }
        composable(Screen.BookingSummary.route) {
            BookingSummaryScreen(navController)
        }
        composable(Screen.Payment.route) {
            PaymentScreen(navController)
        }
        composable("payment_processing") {
            PaymentProcessingScreen(navController)
        }
        composable("payment_success") {
            PaymentSuccessScreen(navController)
        }
        composable(Screen.TicketDetails.route) {
            TicketDetailsScreen(navController)
        }
        composable(Screen.ParcelBooking.route) {
            ParcelScreen(navController)
        }
        composable(Screen.Chat.route) {
            ChatScreen(navController)
        }
        composable("profile") {
            ProfileScreen(navController)
        }
        composable(Screen.CompanyManagement.route) {
            CompanyManagementScreen(navController)
        }
    }
}

