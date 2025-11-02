package com.example.LogiTrack.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
public class WarehouseManager extends User {

    private String name;
    private String contactInfo;

    @ManyToOne
    private Warehouse warehouse;
}

