package com.java.vetclinic.repository;

import com.java.vetclinic.entity.AppointmentService;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentServiceRepository extends JpaRepository<AppointmentService, Long> {
}
