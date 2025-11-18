package io.modelcontextprotocol.sample.server

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

// Extension function to fetch weather alerts for a given state
suspend fun HttpClient.getCurrent(state: String): String {
    // Build the URI using the given state code
    val uri = "v1/current.json?key= &q=${state}&aqi=yes"
    // Request the alerts data from the API
    val response = this.get(uri).body<WeatherApiResponse>()

    // Map each alert feature to a formatted string
    return """
            name: ${response.location.name}
            region: ${response.location.region}
            country: ${response.location.country}
            localtime: ${response.location.localtime}
            temp_c: ${response.current.temp_c}
            humidity: ${response.current.humidity}
        """.trimIndent()
}
@Serializable
data class WeatherApiResponse(
    val location: Location,
    val current: CurrentWeather
)

@Serializable
data class Location(
    val name: String,
    val region: String,
    val country: String,
    val lat: Double,
    val lon: Double,
    val tz_id: String,
    val localtime_epoch: Long,
    val localtime: String
)

@Serializable
data class CurrentWeather(
    val last_updated_epoch: Long,
    val last_updated: String,
    val temp_c: Double,
    val temp_f: Double,
    val is_day: Double,
    val condition: Condition,
    val wind_mph: Double,
    val wind_kph: Double,
    val wind_degree: Double,
    val wind_dir: String,
    val pressure_mb: Double,
    val pressure_in: Double,
    val precip_mm: Double,
    val precip_in: Double,
    val humidity: Double,
    val cloud: Double,
    val feelslike_c: Double,
    val feelslike_f: Double,
    val vis_km: Double,
    val vis_miles: Double,
    val uv: Double,
    val gust_mph: Double,
    val gust_kph: Double,
    val air_quality: AirQuality? = null
)

@Serializable
data class Condition(
    val text: String,
    val icon: String,
    val code: Int
)

@Serializable
data class AirQuality(
    val co: Double,
    val no2: Double,
    val o3: Double,
    val so2: Double,
    val pm2_5: Double,
    val pm10: Double,
    @SerialName("us-epa-index")
    val us_epa_index: Int,
    @SerialName("gb-defra-index")
    val gb_defra_index: Int
)
