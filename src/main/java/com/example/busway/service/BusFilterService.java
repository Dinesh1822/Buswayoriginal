package com.example.busway.service;

import java.sql.Time;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.busway.DTO.UpcomingBusDTO;
import com.example.busway.repo.BusFilterRepository;

@Service
public class BusFilterService {

    @Autowired
    private BusFilterRepository repository;

    public List<UpcomingBusDTO> filter(
            String stopId,
            String fromTime,
            String toTime,
            String busType,
            String destStopId) {

        List<Object[]> rows = repository.filterBuses(
                stopId, fromTime, toTime, busType, destStopId);

        List<UpcomingBusDTO> list = new ArrayList<>();

        for (Object[] r : rows) {

            UpcomingBusDTO dto = new UpcomingBusDTO();

            dto.setTripId(((Number) r[0]).longValue());

            dto.setBusNumber(String.valueOf(r[1]));

            dto.setPlannedArrivalTime(
                    ((Time) r[2]).toLocalTime()
            );

            dto.setRouteName((String) r[3]);

            dto.setTripName((String) r[4]);

            dto.setStatus((String) r[5]);

            list.add(dto);
        }

        return list;
    }
}
