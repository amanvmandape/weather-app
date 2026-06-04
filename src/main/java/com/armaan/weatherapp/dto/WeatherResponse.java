package com.armaan.weatherapp.dto;

public record WeatherResponse(
        CityDto cityDetails,
        WeatherDto weatherDetails
) {
}
