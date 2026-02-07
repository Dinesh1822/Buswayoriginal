package com.example.busway.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.busway.DTO.UpcomingBusDTO;
import com.example.busway.repo.TripStopRepository;

@Service
public class UpcomingBusService {

    @Autowired
    private TripStopRepository tripStopRepository;

    public List<UpcomingBusDTO> getUpcomingBuses(String stopId) {

        List<Object[]> rows =
                tripStopRepository.findUpcomingBuses(
                        stopId,
                        LocalDate.now()
                );

        List<UpcomingBusDTO> result = new ArrayList<>();

        for (Object[] row : rows) {
            UpcomingBusDTO dto = new UpcomingBusDTO();
            dto.setTripId(((Number) row[0]).longValue());
            dto.setTripName((String) row[1]);
            dto.setRouteName((String) row[2]);
            dto.setBusNumber((String) row[3]);
            dto.setPlannedArrivalTime(
                    ((java.sql.Time) row[4]).toLocalTime()
            );
            dto.setStatus((String) row[5]);

            result.add(dto);
        }

        return result;
    }
}

