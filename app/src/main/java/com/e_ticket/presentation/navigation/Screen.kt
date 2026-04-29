package com.e_ticket.presentation.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Welcome : Screen("welcome")
    object Login : Screen("login")
    object Register : Screen("register")
    object OTP : Screen("otp")
    object Home : Screen("home")
    object SearchTrip : Screen("search_trip")
    object SeatSelection : Screen("seat_selection")
    object BookingSummary : Screen("booking_summary")
    object Payment : Screen("payment")
    object TicketDetails : Screen("ticket_details")
    object ParcelBooking : Screen("parcel_booking")
    object ParcelTracking : Screen("parcel_tracking")
    object Profile : Screen("profile")
    object Chat : Screen("chat")
    object CompanyManagement : Screen("company_management")
}