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
@Table(name = "racks")
public class Rack {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private int unitCount;

    @ManyToOne
    @JoinColumn(name = "data_center_id")
    private DataCenter dataCenter;

    @OneToMany
    @JoinColumn(name = "row_rack_id")
    private List<RowRack> rowRack;

}
