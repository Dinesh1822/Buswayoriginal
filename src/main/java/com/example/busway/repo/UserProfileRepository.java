package com.example.busway.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.example.busway.model.UserProfile;

public interface UserProfileRepository extends JpaRepository<UserProfile, Long> {

    // ===== Fetch profile by userId =====
    Optional<UserProfile> findByUserId(Long userId);

    // ===== Fetch only latitude =====
    @Query("SELECT up.latitude FROM UserProfile up WHERE up.userId = :userId")
    Double findLatitudeByUserId(@Param("userId") Long userId);

    // ===== Fetch only longitude =====
    @Query("SELECT up.longitude FROM UserProfile up WHERE up.userId = :userId")
    Double findLongitudeByUserId(@Param("userId") Long userId);

    // ===== Update selected stop id when nearest stop is auto-selected =====
    @Transactional
    @Modifying(clearAutomatically = true)
    @Query(
        value = "UPDATE user_profile SET selected_stop_id = :stopId WHERE user_id = :userId",
        nativeQuery = true
    )
    int updateSelectedStopId(
            @Param("userId") Long userId,
            @Param("stopId") String stopId
    );

    // ===== Email uniqueness check =====
    Optional<UserProfile> findByEmail(String email);
}
