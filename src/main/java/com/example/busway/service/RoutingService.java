package com.example.busway.service;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.busway.enums.TravelMode;


@Service
public class RoutingService {

    private final RestTemplate restTemplate = new RestTemplate();

    public double getRoadDistanceMeters(
            double userLat, double userLng,
            double stopLat, double stopLng,
            TravelMode mode) {

        String profile = (mode == TravelMode.WALK)
                ? "foot"
                : "driving";

        String url = String.format(
            "http://router.project-osrm.org/route/v1/%s/%f,%f;%f,%f?overview=false",
            profile,
            userLng, userLat,
            stopLng, stopLat
        );

        try {
            Map response = restTemplate.getForObject(url, Map.class);
            List routes = (List) response.get("routes");

            if (routes == null || routes.isEmpty()) {
                return -1;
            }

            Map route = (Map) routes.get(0);
            return ((Number) route.get("distance")).doubleValue();

        } catch (Exception e) {
            return -1;
        }
    }
}

