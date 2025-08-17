package io.clickconsultas.clickconsultasmobileandroid.core.config

object AppConfig {
    const val API_BASE_URL = "https://api.clickconsultas.com/"
    const val APP_NAME = "ClickConsultas"
    const val VERSION_NAME = "1.0.0"
    const val VERSION_CODE = 1
    
    // Feature flags
    const val ENABLE_ANALYTICS = true
    const val ENABLE_CRASH_REPORTING = true
    const val ENABLE_PUSH_NOTIFICATIONS = true
    
    // Timeouts
    const val NETWORK_TIMEOUT_SECONDS = 30L
    const val CACHE_SIZE_BYTES = 10 * 1024 * 1024L // 10MB
    
    // Pagination
    const val DEFAULT_PAGE_SIZE = 20
    
    // Location
    const val DEFAULT_LOCATION_UPDATE_INTERVAL = 30000L // 30 seconds
    const val LOCATION_ACCURACY_METERS = 100f
}
