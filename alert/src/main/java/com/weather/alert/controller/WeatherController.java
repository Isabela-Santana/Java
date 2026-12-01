package com.weather.alert.controller;

import com.weather.alert.dto.WeatherCheckResponse;
import com.weather.alert.service.WeatherService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping("/check")
    public WeatherCheckResponse checkWeather(@RequestParam String city) {
        return weatherService.processWeatherCheck(city);
    }
}

//Expõe o endpoint para teste via navegador ou Postman: