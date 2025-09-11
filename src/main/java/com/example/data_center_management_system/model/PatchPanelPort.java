package com.example.data_center_management_system.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "patch_panel_ports")
public class PatchPanelPort {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private int portNumber;

    @ManyToOne
    @JoinColumn(name = "patch_panel_id")
    private PatchPanel patchPanel;

    @ManyToOne
    @JoinColumn(name = "connected_port_id")
    private Port connectedPort;
}
