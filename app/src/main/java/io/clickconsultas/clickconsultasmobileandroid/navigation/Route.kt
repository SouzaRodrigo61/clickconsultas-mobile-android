package io.clickconsultas.clickconsultasmobileandroid.navigation

sealed class Route(val path: String) {
    object Onboarding : Route("onboarding")
    object Auth : Route("auth")
    object Home : Route("home")
    object Search : Route("search")
    object Booking : Route("booking")
    object Appointments : Route("appointments")
    object Profile : Route("profile")
    object Payment : Route("payment")
    
    // Detail routes with parameters
    object DoctorDetail : Route("doctor/{doctorId}") {
        fun createRoute(doctorId: String) = "doctor/$doctorId"
    }
    
    object AppointmentDetail : Route("appointment/{appointmentId}") {
        fun createRoute(appointmentId: String) = "appointment/$appointmentId"
    }
}
