package com.armaan.weatherapp.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record CityDto(
        String name,
        Double latitude,
        Double longitude,
        @JsonProperty("admin1")
        String State,
        String country,
        @JsonProperty("country_code")
        String countryCode,
        String timezone,
        Integer population

) {
}
