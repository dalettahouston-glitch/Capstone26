package com.java.vetclinic.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class AppointmentService {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Appointment appointment;

    @ManyToOne
    private ServiceEntity service;
}
