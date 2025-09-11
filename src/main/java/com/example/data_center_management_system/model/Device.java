package com.example.data_center_management_system.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "devices")
public class Device {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String deviceType;
    private int unitSize;

    @ManyToOne
    @JoinColumn(name = "rack_id")
    private Rack rack;

    @OneToOne
    @JoinColumn(name = "start_unit")
    private Unit unit;

    @OneToMany(mappedBy = "device", cascade = CascadeType.ALL)
    private List<Port> ports;
}
