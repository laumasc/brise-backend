package fr.laumasc.brise_backend.controller;

import fr.laumasc.brise_backend.dto.CurrentWeather;
import fr.laumasc.brise_backend.service.WeatherService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {
    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService){
        this.weatherService = weatherService;
    }

    @GetMapping
    public CurrentWeather getWeather(@RequestParam double latitude,
                                     @RequestParam double longitude){
        return weatherService.getCurrentWeather(latitude, longitude);
    }
}
