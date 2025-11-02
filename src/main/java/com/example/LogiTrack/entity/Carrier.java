package com.example.LogiTrack.entity;

import com.example.LogiTrack.entity.enums.CarrierStatus;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Carrier {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String code;
    private String name;
    private String email;
    private String contactPhone;

    @Enumerated(EnumType.STRING)
    private CarrierStatus status;
}
