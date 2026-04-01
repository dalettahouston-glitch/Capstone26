package com.java.vetclinic.controller;

import com.java.vetclinic.entity.AppointmentService;
import com.java.vetclinic.service.AppointmentServiceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/appointment-services")
public class AppointmentServiceController {

    private final AppointmentServiceService appointmentServiceService;

    public AppointmentServiceController(AppointmentServiceService appointmentServiceService) {
        this.appointmentServiceService = appointmentServiceService;
    }

    @GetMapping
    public List<AppointmentService> getAll() {
        return appointmentServiceService.findAll();
    }

    @PostMapping
    public AppointmentService create(@RequestBody AppointmentService service) {
        return appointmentServiceService.save(service);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        appointmentServiceService.delete(id);
    }
}
