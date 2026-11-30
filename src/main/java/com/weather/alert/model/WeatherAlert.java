package com.weather.alert.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity 
@Table( name = "tb_weather_alert")

public class WeatherAlert {

    @Id 
    @GeneratedValue( strategy = GenerationType.IDENTITY )
    private long id;

    private String city;
    private String alertType;

    @Column( length = 500)
    private String message;

    private LocalDateTime createdAt;

    public WeatherAlert(){}

    public WeatherAlert(String city, String alertType, String message){
        this.city = city;
        this.alertType  = alertType;
        this.message = message;
        this.createdAt = LocalDateTime.now();
    }

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getAlertType() {
		return alertType;
	}

	public void setAlertType(String alertType) {
		this.alertType = alertType;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

    


    
}
