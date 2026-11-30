package com.weather.alert.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.weather.alert.model.WeatherAlert;

public interface WeatherAlertRepository extends JpaRepository<WeatherAlert, Long> {
    List<WeatherAlert> findByCityOrderByCreatedAtDesc(String city);
}


