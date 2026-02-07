package com.example.busway.DTO;

import java.time.LocalTime;

public class UpcomingBusDTO {

    private Long tripId;
    private String tripName;
    private String routeName;
    private String busNumber;
    private LocalTime plannedArrivalTime;
    private String status;
	public Long getTripId() {
		return tripId;
	}
	public void setTripId(Long tripId) {
		this.tripId = tripId;
	}
	public String getTripName() {
		return tripName;
	}
	public void setTripName(String tripName) {
		this.tripName = tripName;
	}
	public String getRouteName() {
		return routeName;
	}
	public void setRouteName(String routeName) {
		this.routeName = routeName;
	}
	public String getBusNumber() {
		return busNumber;
	}
	public void setBusNumber(String busNumber) {
		this.busNumber = busNumber;
	}
	public LocalTime getPlannedArrivalTime() {
		return plannedArrivalTime;
	}
	public void setPlannedArrivalTime(LocalTime plannedArrivalTime) {
		this.plannedArrivalTime = plannedArrivalTime;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}

}

