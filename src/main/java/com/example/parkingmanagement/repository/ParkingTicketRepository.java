package com.example.parkingmanagement.repository;

import com.example.parkingmanagement.model.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParkingTicketRepository extends JpaRepository<Vehicle, Long> {
}
