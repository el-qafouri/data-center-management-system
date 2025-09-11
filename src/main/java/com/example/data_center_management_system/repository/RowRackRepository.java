package com.example.data_center_management_system.repository;

import com.example.data_center_management_system.model.Rack;
import com.example.data_center_management_system.model.RowRack;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RowRackRepository extends JpaRepository<RowRack, Long> {
}
