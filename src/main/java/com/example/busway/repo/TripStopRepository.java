package com.example.busway.repo;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.busway.model.TripStop;

public interface TripStopRepository extends JpaRepository<TripStop, Long> {

    @Query(
        value = """
        SELECT
            t.trip_id,
            t.trip_name,
            r.route_name,
            b.number_plate,
            ts.planned_arrival_time,
            t.status
        FROM trip_stop ts
        JOIN trip t ON ts.trip_id = t.trip_id
        JOIN route r ON t.route_id = r.route_id
        JOIN bus b ON t.bus_id = b.bus_id
        WHERE ts.stop_id = :stopId
          AND t.trip_date = :today
          AND ts.planned_arrival_time >= CURRENT_TIME
          AND t.status IN ('SCHEDULED', 'RUNNING')
        ORDER BY ts.planned_arrival_time
        """,
        nativeQuery = true
    )
    List<Object[]> findUpcomingBuses(String stopId, LocalDate today);
}
