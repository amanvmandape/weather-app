package com.armaan.weatherapp.dto;

import java.time.LocalDateTime;

public record WeatherDto(

        LocalDateTime time,
        Double temperature,
        Double windspeed
) {
}
