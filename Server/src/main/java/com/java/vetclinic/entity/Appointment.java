package com.java.vetclinic.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Entity
@Data
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;
    private LocalTime time;
    private String reason;

    @ManyToOne
    private Pet pet;

    @ManyToOne
    private Vet vet;

    @OneToMany(mappedBy = "appointment")
    private List<AppointmentService> services;
}
