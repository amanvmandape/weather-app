package com.armaan.weatherapp.service;

import com.armaan.weatherapp.dto.CityDto;
import com.armaan.weatherapp.exception.CityNotFoundException;
import org.springframework.stereotype.Service;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Service
public class GeoApiService {
    private final HttpClient client = HttpClient.newHttpClient();
    private final ObjectMapper mapper = new ObjectMapper();

    public GeoApiService(ObjectMapper objectMapper) {
    }

    public CityDto getCityCoordiates(String cityName) {
        String uri = "https://geocoding-api.open-meteo.com/v1/search?name=" + cityName + "&count=1&language=en&format=json";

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
            throw new RuntimeException("Error retrieving city details. Please try again later.");
        }

        JsonNode rootNode = mapper.readTree(response.body());
        JsonNode city = rootNode.path("results").get(0);

        if(!city.isNull() && !city.isMissingNode()){
            return mapper.treeToValue(city, CityDto.class);
        }
        else
        {
            throw new CityNotFoundException("City not found with name "+cityName);
        }

    }

}
