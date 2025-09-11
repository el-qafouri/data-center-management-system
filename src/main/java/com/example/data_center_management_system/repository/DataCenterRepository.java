package com.example.data_center_management_system.repository;

import com.example.data_center_management_system.model.DataCenter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DataCenterRepository extends JpaRepository<DataCenter, Long> {
}
