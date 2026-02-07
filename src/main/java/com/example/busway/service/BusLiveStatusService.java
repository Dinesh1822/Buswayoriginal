package com.example.busway.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.busway.DTO.BusLiveStatusResponse;
import com.example.busway.repo.BusLocationRepository;
@Service
public class BusLiveStatusService {

    @Autowired
    private BusLocationRepository repo;

    public BusLiveStatusResponse getDashboard(Long busId) {

        Object[] d = repo.getBusDashboard(busId);

        BusLiveStatusResponse r = new BusLiveStatusResponse();

        r.setBusNumber((String) d[0]);
        r.setBusType((String) d[1]);
        r.setLatitude((Double) d[2]);
        r.setLongitude((Double) d[3]);
        r.setSpeed((Double) d[4]);
        r.setNextStop((String) d[6]);
        r.setEtaMinutes(((Number) d[7]).intValue());
        r.setArrivalTime((String) d[8]);
        r.setFromPlace((String) d[9]);
        r.setToPlace((String) d[10]);

        return r;
    }
}
