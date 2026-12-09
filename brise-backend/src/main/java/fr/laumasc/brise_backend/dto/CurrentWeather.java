package fr.laumasc.brise_backend.dto;

public record CurrentWeather(
        double temperature,
        double windSpeed,
        int weatherCode
) {}
