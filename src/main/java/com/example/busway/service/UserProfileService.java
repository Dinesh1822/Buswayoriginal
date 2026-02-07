package com.example.busway.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.busway.DTO.SetupProfileRequest;
import com.example.busway.model.UserProfile;
import com.example.busway.repo.UserProfileRepository;

@Service
public class UserProfileService {

    @Autowired
    private UserProfileRepository repository;

    public void setupProfile(Long userId, SetupProfileRequest request) {

        UserProfile profile = repository.findByUserId(userId)
                .orElse(new UserProfile());

        profile.setUserId(userId);

        // ===== First Name =====
        if (request.getFirstName() != null && !request.getFirstName().trim().isEmpty()) {
            profile.setFirstName(request.getFirstName().trim());
        }

        // ===== Last Name =====
        if (request.getLastName() != null && !request.getLastName().trim().isEmpty()) {
            profile.setLastName(request.getLastName().trim());
        }

        // ===== Contact Number Validation =====
        if (request.getContactNumber() != null) {
            String phone = request.getContactNumber().trim();

            if (!phone.matches("\\d{10}")) {
                throw new IllegalArgumentException("Contact number must be exactly 10 digits");
            }

            profile.setContactNumber(phone);
        }

        // ===== Email Validation & Uniqueness =====
        if (request.getEmail() != null) {
            String email = request.getEmail().trim();

            if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
                throw new IllegalArgumentException("Invalid email format");
            }

            Optional<UserProfile> existing = repository.findByEmail(email);
            if (existing.isPresent() && !existing.get().getUserId().equals(userId)) {
                throw new IllegalArgumentException("Email already used by another user");
            }

            profile.setEmail(email);
        }

        // ===== Age =====
        if (request.getAge() != null) {
            profile.setAge(request.getAge());
        }

        // ===== Gender =====
        if (request.getGender() != null) {
            profile.setGender(request.getGender());
        }

        // ===== Travel Type =====
        if (request.getTravelType() != null) {
            profile.setTravelType(request.getTravelType());
        }

        // ===== Accessibility =====
        if (request.getAccessibility() != null) {
            profile.setAccessibility(request.getAccessibility());
        }

        // ===== Preferred Language =====
        if (request.getPreferredLanguage() != null && !request.getPreferredLanguage().trim().isEmpty()) {
            profile.setPreferredLanguage(request.getPreferredLanguage().trim());
        }

        repository.save(profile);
    }
}
