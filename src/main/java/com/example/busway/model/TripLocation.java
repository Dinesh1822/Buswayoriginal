package com.example.busway.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(
    name = "trip_location",
    indexes = {
        @Index(name = "idx_trip_time", columnList = "trip_id, recorded_at"),
        @Index(name = "idx_bus_time", columnList = "bus_id, recorded_at")
    }
)
public class TripLocation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "location_id")
    private Long locationId;

    
	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "trip_id", nullable = false)
    private Trip trip;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bus_id", nullable = false)
    private Bus bus;

    @Column(nullable = true)
    private Double latitude;

    @Column(nullable = true)
    private Double longitude;


    @Column()
    private Double speed;

    @Column
    private Integer heading;
    
    @Column(name = "started_time")
    private LocalTime startedTime;

	@Column(name = "recorded_at", updatable = false)
    private LocalDateTime recordedAt;
	
	@Column(name = "distance_covered")
    private Double distanceCovered;

    
    public Long getLocationId() {
		return locationId;
	}

	public void setLocationId(Long locationId) {
		this.locationId = locationId;
	}

	public Trip getTrip() {
		return trip;
	}

	public void setTrip(Trip trip) {
		this.trip = trip;
	}

	public Bus getBus() {
		return bus;
	}

	public void setBus(Bus bus) {
		this.bus = bus;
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

	public Double getSpeed() {
		return speed;
	}

	public void setSpeed(Double speed) {
		this.speed = speed;
	}

	public Integer getHeading() {
		return heading;
	}

	public void setHeading(Integer heading) {
		this.heading = heading;
	}
	
	public LocalTime getStartedTime() {
		return startedTime;
	}

	public void setStartedTime(LocalTime startedTime) {
		this.startedTime = startedTime;
	}

	public LocalDateTime getRecordedAt() {
		return recordedAt;
	}
	
    public Double getDistanceCovered() {
		return distanceCovered;
	}

	public void setDistanceCovered(Double distanceCovered) {
		this.distanceCovered = distanceCovered;
	}

	public void setUpdatedTime(LocalDateTime now) {
		this.recordedAt = now;
	}
}
