package com.weather.alert.dto;

import java.util.List;

public record WeatherCheckResponse(

    String city,
    Double temperature,
    Integer humidity,
    Double windSpeed,
    String condition,
    List<String> alertsGenerated



) {

}
