package com.example.busway.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.busway.model.TripStop;

public interface BusFilterRepository extends JpaRepository<TripStop, Long> {

    @Query(value = """
    SELECT DISTINCT
        t.trip_id,
        t.bus_id,                    
        ts.planned_arrival_time,
        b.bus_type,
        t.trip_name,
        t.status
    FROM trip_stop ts
    JOIN trip t ON t.trip_id = ts.trip_id
    JOIN bus b ON b.bus_id = t.bus_id
    LEFT JOIN trip_stop ts2 ON ts.trip_id = ts2.trip_id
    WHERE
        ts.stop_id = :stopId
        AND ts.skipped = 0
        AND t.status = 'SCHEDULED'
        AND t.trip_date = CURDATE()
        AND ts.planned_arrival_time > CURTIME()

        AND (:fromTime IS NULL OR :toTime IS NULL
             OR ts.planned_arrival_time BETWEEN :fromTime AND :toTime)

        AND (:busType IS NULL OR b.bus_type = :busType)

        AND (:destStopId IS NULL
             OR (ts2.stop_id = :destStopId
                 AND ts2.stop_order > ts.stop_order))

    ORDER BY ts.planned_arrival_time
    """, nativeQuery = true)
    List<Object[]> filterBuses(
            @Param("stopId") String stopId,
            @Param("fromTime") String fromTime,
            @Param("toTime") String toTime,
            @Param("busType") String busType,
            @Param("destStopId") String destStopId
    );
}
