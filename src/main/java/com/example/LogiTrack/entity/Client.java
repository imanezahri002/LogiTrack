package com.example.LogiTrack.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "clients")

@EqualsAndHashCode(callSuper = true)
public class Client extends User {

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String adresse;
}
