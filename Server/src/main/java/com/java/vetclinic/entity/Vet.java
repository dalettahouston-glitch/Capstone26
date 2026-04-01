package com.java.vetclinic.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Vet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String specialty;
}