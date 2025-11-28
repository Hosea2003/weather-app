package com.rindra.weatherapp.service

interface WeatherApi {
    suspend fun getTemperature(city: String): Double
}

class WeatherService(private val api: WeatherApi) {
    suspend fun getCityTemperature(city: String): String {
        val temperature = api.getTemperature(city)

        return if (temperature > 30) {
            "Hot"
        } else {
            "Cold"
        }
    }
}