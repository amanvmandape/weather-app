package com.armaan.weatherapp.service;

import com.armaan.weatherapp.dto.CityDto;
import com.armaan.weatherapp.dto.WeatherDto;
import org.springframework.stereotype.Service;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Service
public class WeatherApiService {

    private final HttpClient client =  HttpClient.newBuilder().build();
    private final ObjectMapper mapper = new ObjectMapper();

    public WeatherDto getWeather(CityDto city) {
        String latitude = String.format("%.2f", city.latitude());
        String longitude = String.format("%.2f", city.longitude());
        String uri = "https://api.open-meteo.com/v1/forecast?latitude="+latitude+"&longitude="+longitude+"&current_weather=true";

        HttpRequest request = HttpRequest
                .newBuilder()
                .header("Accept", "application/json")
                .uri(URI.create(uri))
                .GET()
                .build();
        HttpResponse<String> response = null;
        try {
            response = client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (Exception e) {
            throw new RuntimeException("Error retrieving weather details. Please try again later.");
        }
        JsonNode rootNode = mapper.readTree(response.body());
        JsonNode currentWeather = rootNode.path("current_weather");

        if(!currentWeather.isNull() && !currentWeather.isMissingNode()){
            return mapper.treeToValue(currentWeather, WeatherDto.class);
        }
        else
        {
            throw new RuntimeException("Error retrieving weather details. Please try again later.");
        }
    }
}
