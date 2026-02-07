package com.example.busway.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.busway.DTO.LocationConstants;
import com.example.busway.DTO.NearbyStopDTO;
import com.example.busway.enums.TravelMode;
import com.example.busway.model.UserProfile;
import com.example.busway.repo.StopRepository;
import com.example.busway.repo.UserProfileRepository;
import com.example.busway.util.GeoUtil;

@Service
public class NearbyStopService {

    @Autowired
    private StopRepository stopRepository;

    @Autowired
    private RoutingService routingService;

    @Autowired
    private UserProfileRepository userProfileRepository;

    public List<NearbyStopDTO> getNearbyStops(Long userId) {

        // 1️⃣ Fetch user profile (FIXED)
        UserProfile profile = userProfileRepository.findByUserId(userId)
                .orElseThrow(() ->
                        new IllegalStateException(
                                "UserProfile not found for userId: " + userId
                        )
                );

        if (profile.getLatitude() == null || profile.getLongitude() == null) {
            throw new IllegalStateException(
                    "User location not set for userId: " + userId
            );
        }

        double userLat = profile.getLatitude();
        double userLng = profile.getLongitude();

        // 2️⃣ Fetch nearby stops (air distance)
        List<Object[]> stops = stopRepository.findNearbyStops(
                userLat,
                userLng,
                LocationConstants.SEARCH_RADIUS_KM,
                LocationConstants.MAX_STOPS
        );

        List<NearbyStopDTO> result = new ArrayList<>();

        if (stops == null || stops.isEmpty()) {
            return result;
        }

        NearbyStopDTO nearest = null;

        // 3️⃣ Process each stop
        for (Object[] row : stops) {

            String stopId = (String) row[0];
            String stopName = (String) row[1];
            double stopLat = ((Number) row[2]).doubleValue();
            double stopLng = ((Number) row[3]).doubleValue();

            double airKm = GeoUtil.haversineKm(
                    userLat, userLng, stopLat, stopLng
            );

            TravelMode mode =
                    airKm <= 1.0 ? TravelMode.WALK : TravelMode.CAR;

            double roadMeters = routingService.getRoadDistanceMeters(
                    userLat, userLng, stopLat, stopLng, mode
            );

            double finalDistance = validateDistance(
                    airKm, roadMeters, mode
            );

            if (finalDistance < 0) {
                finalDistance = airKm * 1000 * 1.2;
            }

            NearbyStopDTO dto = new NearbyStopDTO();
            dto.setStopId(stopId);
            dto.setStopName(stopName);
            dto.setDistanceMeters(finalDistance);
            dto.setTravelMode(mode.name());
            dto.setSelected(false);

            if (nearest == null ||
                finalDistance < nearest.getDistanceMeters()) {
                nearest = dto;
            }

            result.add(dto);
        }

        // 4️⃣ Auto-select nearest stop if within threshold
        if (nearest != null &&
            nearest.getDistanceMeters()
                <= LocationConstants.AUTO_SELECT_DISTANCE_METERS) {

            nearest.setSelected(true);

            userProfileRepository.updateSelectedStopId(
                    userId,
                    nearest.getStopId()
            );
        }

        return result;
    }

    // 🧠 Distance sanity check
    private double validateDistance(
            double airKm,
            double roadMeters,
            TravelMode mode) {

        if (roadMeters <= 0) {
            return -1;
        }

        double roadKm = roadMeters / 1000;
        double maxFactor =
                mode == TravelMode.WALK ? 1.8 : 3.0;

        if (roadKm < airKm || roadKm > airKm * maxFactor) {
            return -1;
        }

        return roadMeters;
    }
}
