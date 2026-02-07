package com.example.busway.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.busway.DTO.BusLiveStatusResponse;
import com.example.busway.DTO.NearbyStopDTO;
import com.example.busway.DTO.UpcomingBusDTO;
import com.example.busway.service.BusFilterService;
import com.example.busway.service.BusLiveStatusService;
import com.example.busway.service.NearbyStopService;
import com.example.busway.service.UpcomingBusService;

@RestController
@RequestMapping("/api/home")
public class HomeController {

    @Autowired
    private NearbyStopService nearbyStopService;

    @Autowired
    private UpcomingBusService upcomingBusService;

    @Autowired
    private BusFilterService busFilterService;
    

    @Autowired
    private BusLiveStatusService buslivestatusservice;

    @GetMapping("/nearby-stops")
    public List<NearbyStopDTO> getNearbyStops(
            @RequestHeader("X-USER-ID") Long userId) {
        return nearbyStopService.getNearbyStops(userId);
    }

    @GetMapping("/stop/{stopId}")
    public List<UpcomingBusDTO> getUpcomingBuses(
            @PathVariable String stopId) {
        return upcomingBusService.getUpcomingBuses(stopId);
    }

    @GetMapping("/stop/{stopId}/filter")
    public List<UpcomingBusDTO> filterBuses(
            @PathVariable String stopId,
            @RequestParam(required = false) String fromTime,
            @RequestParam(required = false) String toTime,
            @RequestParam(required = false) String busType,
            @RequestParam(required = false) String destStopId) {

        return busFilterService.filter(
                stopId, fromTime, toTime, busType, destStopId);
    }

    @GetMapping("/dashboard/{busId}")
    public BusLiveStatusResponse dashboard(@PathVariable Long busId) {
        return buslivestatusservice.getDashboard(busId);
    }

}
