package com.java.vetclinic.service;

import com.java.vetclinic.entity.AppointmentService;
import com.java.vetclinic.repository.AppointmentServiceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentServiceService {

    private final AppointmentServiceRepository appointmentServiceRepository;

    public AppointmentServiceService(AppointmentServiceRepository appointmentServiceRepository) {
        this.appointmentServiceRepository = appointmentServiceRepository;
    }

    public List<AppointmentService> findAll() {
        return appointmentServiceRepository.findAll();
    }

    public AppointmentService save(AppointmentService service) {
        return appointmentServiceRepository.save(service);
    }

    public void delete(Long id) {
        appointmentServiceRepository.deleteById(id);
    }
}
