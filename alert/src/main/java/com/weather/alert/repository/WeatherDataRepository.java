package com.weather.alert.repository;

import com.weather.alert.model.WeatherData;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface WeatherDataRepository extends JpaRepository<WeatherData, Long> {
    Optional<WeatherData> findTopByCityOrderByTimestampDesc(String city);
}