package com.example.data_center_management_system.repository;

import com.example.data_center_management_system.model.PatchPanelPort;
import com.example.data_center_management_system.model.Rack;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatchPanelPortRepository extends JpaRepository<PatchPanelPort, Long> {
}
