package com.example.parcelManagement.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.parcelManagement.enums.Role;
import com.example.parcelManagement.model.Officer;
import com.example.parcelManagement.model.User;
import com.example.parcelManagement.repository.OfficerRepository;
import com.example.parcelManagement.repository.UserRepository;

@Service
public class OfficerService {

	@Autowired
    private OfficerRepository officerRepository;

    @Autowired
    private UserRepository userRepository;

    public Officer registerOfficer(User user) {
        // Set role to OFFICER
        user.setRole(Role.OFFICER);

        // Save user first
        User savedUser = userRepository.save(user);

        // Create Officer linked to User
        Officer officer = new Officer();
        officer.setUser(savedUser);

        // Save officer
        return officerRepository.save(officer);
    }
	
	
}
