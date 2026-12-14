package com.ainshams.railway;

import jakarta.persistence.*;

@Entity
@Table(name = "station")
public class Station {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "station_id")
    private Integer stationId;

    @Column(name = "station_name", nullable = false, unique = true, length = 100)
    private String stationName;

    @Column(name = "city", nullable = false, length = 50)
    private String city;

    public Station() {
    }

    public Station(String stationName, String city) {
        this.stationName = stationName;
        this.city = city;
    }

    // Getters & Setters
    public Integer getStationId() {
        return stationId;
    }

    public void setStationId(Integer stationId) {
        this.stationId = stationId;
    }

    public String getStationName() {
        return stationName;
    }

    public void setStationName(String stationName) {
        this.stationName = stationName;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
}