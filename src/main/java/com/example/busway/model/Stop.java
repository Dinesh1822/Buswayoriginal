package com.example.busway.model;

import jakarta.persistence.*;

@Entity
@Table(name = "stop")
public class Stop {

    @Id
    @Column(name = "stop_id", length = 10)
    private String stopId;

    


	@Column(name = "stop_name", nullable = false, length = 100)
    private String stopName;

    @Column(nullable = false)
    private Double latitude;

    @Column(nullable = false)
    private Double longitude;

    @Enumerated(EnumType.STRING)
    @Column(name = "stop_type", nullable = false)
    private StopType stopType;

    
    public enum StopType {
        RURAL_STOP,
        TOWN_STOP,
        BUS_TERMINAL,
        BUS_STAND,
        RAILWAY_STATION,
        MARKET_STOP,
        JUNCTION
    }
    
    
    public String getStopId() {
		return stopId;
	}


	public void setStopId(String stopId) {
		this.stopId = stopId;
	}


	public String getStopName() {
		return stopName;
	}


	public void setStopName(String stopName) {
		this.stopName = stopName;
	}


	public Double getLatitude() {
		return latitude;
	}


	public void setLatitude(Double latitude) {
		this.latitude = latitude;
	}


	public Double getLongitude() {
		return longitude;
	}


	public void setLongitude(Double longitude) {
		this.longitude = longitude;
	}


	public StopType getStopType() {
		return stopType;
	}


	public void setStopType(StopType stopType) {
		this.stopType = stopType;
	}
}

