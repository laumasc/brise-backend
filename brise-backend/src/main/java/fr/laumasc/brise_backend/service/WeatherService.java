package fr.laumasc.brise_backend.service;

import fr.laumasc.brise_backend.dto.CurrentWeather;
import fr.laumasc.brise_backend.dto.OpenMeteoResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class WeatherService {
    private final RestClient restClient;

    public WeatherService(RestClient openMeteoClient){
        this.restClient = openMeteoClient;
    }

    public CurrentWeather getCurrentWeather(double latitude, double longitude){
        OpenMeteoResponse response = restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/v1/forecast")
                        .queryParam("latitude", latitude)
                        .queryParam("longitude", longitude)
                        .queryParam("current", "temperature_2m,wind_speed_10m,weather_code")
                        .build())
                .retrieve()
                .body(OpenMeteoResponse.class);

        if(response == null || response.current() == null){
            throw new IllegalStateException("Réponse Open-Meteo vide");
        }

        OpenMeteoResponse.Current c = response.current();
        return new CurrentWeather(c.temperature(), c.windSpeed(), c.weatherCode());
    }
}
