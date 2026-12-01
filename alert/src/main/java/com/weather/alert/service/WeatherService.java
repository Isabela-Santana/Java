package com.weather.alert.service;

import com.weather.alert.dto.WeatherApiResponse;
import com.weather.alert.dto.WeatherCheckResponse;
import com.weather.alert.model.WeatherAlert;
import com.weather.alert.model.WeatherData;
import com.weather.alert.repository.WeatherAlertRepository;
import com.weather.alert.repository.WeatherDataRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class WeatherService {

    @Value("${weather.api.key}")
    private String apiKey;

    private final WeatherDataRepository weatherDataRepository;
    private final WeatherAlertRepository alertRepository;
    private final RestTemplate restTemplate = new RestTemplate();

    public WeatherService(WeatherDataRepository weatherDataRepository, WeatherAlertRepository alertRepository) {
        this.weatherDataRepository = weatherDataRepository;
        this.alertRepository = alertRepository;
    }

    public WeatherCheckResponse processWeatherCheck(String city) {
        String url = String.format(
    "https://api.openweathermap.org/data/2.5/weather?q=%s&appid=%s&units=metric&lang=pt_br",
    city, apiKey
);
        WeatherApiResponse response = restTemplate.getForObject(url, WeatherApiResponse.class);

        if (response == null) {
            throw new RuntimeException("Não foi possível obter dados climáticos para: " + city);
        }

        Double currentTemp = response.getMain().getTemp();
        Integer currentHumidity = response.getMain().getHumidity();
        Double currentWind = response.getWind().getSpeed();
        String condition = response.getWeather().get(0).getMain();
        String conditionPt = translateCondition(condition);
        
        List<String> generatedAlerts = new ArrayList<>();

        if (currentWind > 15.0) {
            String msg = "Vento severo detectado: " + currentWind + " m/s";
            saveAlert(city, "VENTO_FORTE", msg);
            generatedAlerts.add(msg);
        }

        if (condition.equalsIgnoreCase("Thunderstorm") || condition.equalsIgnoreCase("Rain")) {
            String msg = "Condição de chuva/tempestade detectada: " + condition;
            saveAlert(city, "TEMPESTADE", msg);
            generatedAlerts.add(msg);
        }

        Optional<WeatherData> lastRecord = weatherDataRepository.findTopByCityOrderByTimestampDesc(city);
        if (lastRecord.isPresent()) {
            double tempDiff = Math.abs(currentTemp - lastRecord.get().getTemperature());
            if (tempDiff >= 3.0) {
                String msg = String.format("Variação brusca de %.1f°C detectada!", tempDiff);
                saveAlert(city, "VARIAÇÃO_BRUSCA", msg);
                generatedAlerts.add(msg);
            }
        }

        WeatherData data = new WeatherData(
            city,
            currentTemp,
            currentHumidity,
            currentWind,
            response.getWeather().get(0).getDescription(),
            null
        );
        weatherDataRepository.save(data);

        return new WeatherCheckResponse(
            city,
            currentTemp,
            currentHumidity,
            currentWind,           
            condition, generatedAlerts
            
        );
    }

    private void saveAlert(String city, String type, String message) {
        WeatherAlert alert = new WeatherAlert(city, type, message);
        alertRepository.save(alert);
        System.out.println("[ALERTA GERADO E SALVO]: " + city + " - " + message);
    }

    private String translateCondition(String condition) {
        if (condition == null) return "Desconhecido";
        return switch (condition.toLowerCase()) {
            case "clear" -> "Céu limpo";
            case "clouds" -> "Nublado";
            case "rain" -> "Chuva";
            case "drizzle" -> "Garoa";
            case "thunderstorm" -> "Tempestade";
            case "snow" -> "Neve";
            case "mist", "fog", "haze" -> "Neblina";
            default -> condition;
        };
    }
}