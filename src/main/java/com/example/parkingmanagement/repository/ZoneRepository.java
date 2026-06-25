package com.example.parkingmanagement.repository;

import com.example.parkingmanagement.model.entity.Zone;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ZoneRepository extends JpaRepository<Zone, Long> {

}
