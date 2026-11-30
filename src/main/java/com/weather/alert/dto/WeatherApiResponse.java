package com.weather.alert.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class WeatherApiResponse {

    @JsonProperty("main")
    private MainData main;

    @JsonProperty("wind")
    private WindData wind;

    @JsonProperty("weather")
    private List<WeatherDescription> weather;

    public MainData getMain() { return main; }
    public WindData getWind() { return wind; }
    public List<WeatherDescription> getWeather() { return weather; }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class MainData {
        private Double temp;
        private Integer humidity;
        public Double getTemp() { return temp; }
        public Integer getHumidity() { return humidity; }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class WindData {
        private Double speed;
        public Double getSpeed() { return speed; }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class WeatherDescription {
        private String main;
        private String description;
        public String getMain() { return main; }
        public String getDescription() { return description; }
    }
}