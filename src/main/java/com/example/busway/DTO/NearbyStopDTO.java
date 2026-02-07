package com.example.busway.DTO;

import com.example.busway.enums.TravelMode;

public class NearbyStopDTO {

    private String stopId;
    private String stopName;
    private double distanceMeters;
    private boolean selected;
    private String travelMode;
    
    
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
	public double getDistanceMeters() {
		return distanceMeters;
	}
	public void setDistanceMeters(double distanceMeters) {
		this.distanceMeters = distanceMeters;
	}
	public boolean isSelected() {
		return selected;
	}
	public void setSelected(boolean selected) {
		this.selected = selected;
	}
	public String getTravelMode() {
		return travelMode;
	}
	public void setTravelMode(String travelMode) {
		this.travelMode = travelMode;
	}

    // getters & setters
}
