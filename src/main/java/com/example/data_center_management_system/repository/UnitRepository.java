package com.example.data_center_management_system.repository;

import com.example.data_center_management_system.model.Role;
import com.example.data_center_management_system.model.Unit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UnitRepository extends JpaRepository<Unit, Long> {
}
