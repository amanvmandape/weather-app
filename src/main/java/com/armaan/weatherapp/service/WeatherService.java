package com.armaan.weatherapp.service;

import com.armaan.weatherapp.dto.CityDto;
import com.armaan.weatherapp.dto.WeatherDto;
import com.armaan.weatherapp.dto.WeatherResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class WeatherService {

    private final GeoApiService geoApiService;
    private final WeatherApiService weatherApiService;

    @Cacheable("weatherReports")
    public WeatherResponse getWeatherDetails(String cityName) {
        CityDto cityDto = geoApiService.getCityCoordiates(cityName);
        WeatherDto weatherDto = weatherApiService.getWeather(cityDto);

        return new WeatherResponse(cityDto,weatherDto);

    }
}
