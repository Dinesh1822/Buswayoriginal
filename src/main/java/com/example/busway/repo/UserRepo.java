package com.example.busway.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.busway.model.Users;

public interface UserRepo extends JpaRepository<Users, Integer> {

    Users findByUsername(String username);
    Users findByEmailId(String emailId);
    Users findByPhoneNo(String phoneNo);
}
