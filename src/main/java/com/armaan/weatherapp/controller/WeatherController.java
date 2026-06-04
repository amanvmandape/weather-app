package com.armaan.weatherapp.controller;

import com.armaan.weatherapp.dto.WeatherDto;
import com.armaan.weatherapp.dto.WeatherResponse;
import com.armaan.weatherapp.service.WeatherService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/weather")
@RestController
@RequiredArgsConstructor
public class WeatherController {
    private final WeatherService weatherService;

    @GetMapping("/{cityName}")
    public ResponseEntity<WeatherResponse> getWeather(@PathVariable String cityName){
        WeatherResponse report = weatherService.getWeatherDetails(cityName);
        return ResponseEntity.ok(report);
    }
}
