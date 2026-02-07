package com.example.busway.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.busway.model.Stop;

public interface StopRepository extends JpaRepository<Stop, String>{
	
	@Query(value = """
		    SELECT 
		        s.stop_id,
		        s.stop_name,
		        s.latitude,
		        s.longitude
		    FROM stop s
		    WHERE
		        (6371 * ACOS(
		            COS(RADIANS(:userLat)) *
		            COS(RADIANS(s.latitude)) *
		            COS(RADIANS(s.longitude) - RADIANS(:userLng)) +
		            SIN(RADIANS(:userLat)) *
		            SIN(RADIANS(s.latitude))
		        )) <= :radius
		    ORDER BY
		        (6371 * ACOS(
		            COS(RADIANS(:userLat)) *
		            COS(RADIANS(s.latitude)) *
		            COS(RADIANS(s.longitude) - RADIANS(:userLng)) +
		            SIN(RADIANS(:userLat)) *
		            SIN(RADIANS(s.latitude))
		        ))
		    LIMIT :limit
		    """, nativeQuery = true)
		List<Object[]> findNearbyStops(
		    @Param("userLat") double userLat,
		    @Param("userLng") double userLng,
		    @Param("radius") double radius,
		    @Param("limit") int limit
		);

	    

}
