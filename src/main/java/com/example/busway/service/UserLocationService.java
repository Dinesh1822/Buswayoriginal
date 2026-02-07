package com.example.busway.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.busway.DTO.UserLocation;
import com.example.busway.repo.UserProfileRepository;

@Service
public class UserLocationService {

    @Autowired
    private UserProfileRepository userProfileRepository;

    public UserLocation getUserLocation(Long userId) {
    	Double lat = userProfileRepository.findLatitudeByUserId(userId);
    	Double lon = userProfileRepository.findLongitudeByUserId(userId);
        return new UserLocation(lat,lon);
    }
}
