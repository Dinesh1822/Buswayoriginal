package com.example.busway.DTO;

public class BusLiveStatusResponse {

	 private String busNumber;
	    private String busType;

	    private double latitude;
	    private double longitude;
	    private double speed;

	    private String fromPlace;
	    private String toPlace;

	    private String nextStop;
	    private int etaMinutes;
	    private String arrivalTime;
		public String getBusNumber() {
			return busNumber;
		}
		public void setBusNumber(String busNumber) {
			this.busNumber = busNumber;
		}
		public String getBusType() {
			return busType;
		}
		public void setBusType(String busType) {
			this.busType = busType;
		}
		public double getLatitude() {
			return latitude;
		}
		public void setLatitude(double latitude) {
			this.latitude = latitude;
		}
		public double getLongitude() {
			return longitude;
		}
		public void setLongitude(double longitude) {
			this.longitude = longitude;
		}
		public double getSpeed() {
			return speed;
		}
		public void setSpeed(double speed) {
			this.speed = speed;
		}
		public String getFromPlace() {
			return fromPlace;
		}
		public void setFromPlace(String fromPlace) {
			this.fromPlace = fromPlace;
		}
		public String getToPlace() {
			return toPlace;
		}
		public void setToPlace(String toPlace) {
			this.toPlace = toPlace;
		}
		public String getNextStop() {
			return nextStop;
		}
		public void setNextStop(String nextStop) {
			this.nextStop = nextStop;
		}
		public int getEtaMinutes() {
			return etaMinutes;
		}
		public void setEtaMinutes(int etaMinutes) {
			this.etaMinutes = etaMinutes;
		}
		public String getArrivalTime() {
			return arrivalTime;
		}
		public void setArrivalTime(String arrivalTime) {
			this.arrivalTime = arrivalTime;
		}
	    
}
