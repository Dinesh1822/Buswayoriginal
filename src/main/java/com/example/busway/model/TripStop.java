package com.example.busway.model;

import jakarta.persistence.*;

import java.time.LocalTime;

@Entity
@Table(
    name = "trip_stop",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = {"trip_id", "stop_order"})
    }
)
public class TripStop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "trip_stop_id")
    private Integer tripStopId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "trip_id", nullable = false)
    private Trip trip;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "stop_id", nullable = false)
    private Stop stop;

    @Column(name = "stop_order", nullable = false)
    private Integer stopOrder;

    @Column(name = "planned_arrival_time", nullable = false)
    private LocalTime plannedArrivalTime;

    @Column(name = "actual_arrival_time")
    private LocalTime actualArrivalTime;

    @Column(nullable = false)
    private Boolean skipped = false;
    
    @Column(name = "next_stop_distance")
    private Double nextStopDistance;

	public Integer getTripStopId() {
		return tripStopId;
	}

	public void setTripStopId(Integer tripStopId) {
		this.tripStopId = tripStopId;
	}

	public Trip getTrip() {
		return trip;
	}

	public void setTrip(Trip trip) {
		this.trip = trip;
	}

	public Stop getStop() {
		return stop;
	}

	public void setStop(Stop stop) {
		this.stop = stop;
	}

	public Integer getStopOrder() {
		return stopOrder;
	}

	public void setStopOrder(Integer stopOrder) {
		this.stopOrder = stopOrder;
	}

	public LocalTime getPlannedArrivalTime() {
		return plannedArrivalTime;
	}

	public void setPlannedArrivalTime(LocalTime plannedArrivalTime) {
		this.plannedArrivalTime = plannedArrivalTime;
	}

	public LocalTime getActualArrivalTime() {
		return actualArrivalTime;
	}

	public void setActualArrivalTime(LocalTime actualArrivalTime) {
		this.actualArrivalTime = actualArrivalTime;
	}

	public Boolean getSkipped() {
		return skipped;
	}

	public void setSkipped(Boolean skipped) {
		this.skipped = skipped;
	}

	public Double getNextStopDistance() {
		return nextStopDistance;
	}

	public void setNextStopDistance(Double nextStopDistance) {
		this.nextStopDistance = nextStopDistance;
	}
}

