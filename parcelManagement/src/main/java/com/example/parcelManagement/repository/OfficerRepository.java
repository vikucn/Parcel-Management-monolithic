package com.example.parcelManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.parcelManagement.model.Officer;

@Repository
public interface OfficerRepository extends JpaRepository<Officer,Integer>{

}
