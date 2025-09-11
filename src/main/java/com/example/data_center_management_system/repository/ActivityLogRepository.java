package com.example.data_center_management_system.repository;

import com.example.data_center_management_system.model.ActivityLog;
import com.example.data_center_management_system.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ActivityLogRepository extends JpaRepository<ActivityLog, Long> {
}
