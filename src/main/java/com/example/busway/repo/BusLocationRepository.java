package com.example.busway.repo;

import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.example.busway.model.BusTelemetry;
import org.springframework.data.jpa.repository.JpaRepository; 

@Repository
public interface BusLocationRepository extends JpaRepository<BusTelemetry, Long> {

    @Query(value = """
    SELECT 
        b.reg_no AS busNumber,
        b.bus_type AS busType,

        bt.latitude,
        bt.longitude,
        bt.speed,

        t.trip_name,
        s_next.stop_name AS nextStop,

        TIMESTAMPDIFF(MINUTE, NOW(),
            TIMESTAMP(CONCAT(t.trip_date,' ', ts_next.planned_arrival_time))
        ) AS etaMinutes,

        TIME_FORMAT(ts_next.planned_arrival_time, '%h:%i %p') AS arrivalTime,

        s_start.stop_name AS fromPlace,
        s_end.stop_name AS toPlace

    FROM bus_telemetry bt

    JOIN bus b ON b.bus_id = bt.bus_id
    JOIN trip t ON t.trip_id = bt.trip_id

    -- Next Stop
    JOIN trip_stop ts_next 
        ON ts_next.trip_id = t.trip_id
        AND ts_next.stop_order = (
            SELECT MIN(stop_order)
            FROM trip_stop
            WHERE trip_id = t.trip_id
            AND actual_arrival_time IS NULL
        )

    JOIN stop s_next ON s_next.stop_id = ts_next.stop_id

    -- From Stop (first stop)
    JOIN trip_stop ts_start 
        ON ts_start.trip_id = t.trip_id
        AND ts_start.stop_order = 1
    JOIN stop s_start ON s_start.stop_id = ts_start.stop_id

    -- To Stop (last stop)
    JOIN trip_stop ts_end 
        ON ts_end.trip_id = t.trip_id
        AND ts_end.stop_order = (
            SELECT MAX(stop_order)
            FROM trip_stop
            WHERE trip_id = t.trip_id
        )
    JOIN stop s_end ON s_end.stop_id = ts_end.stop_id

    WHERE bt.bus_id = :busId
    ORDER BY bt.recorded_at DESC
    LIMIT 1
    """, nativeQuery = true)
    Object[] getBusDashboard(Long busId);
}

