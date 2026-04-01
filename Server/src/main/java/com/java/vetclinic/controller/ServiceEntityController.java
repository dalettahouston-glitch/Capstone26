package com.java.vetclinic.controller;

import com.java.vetclinic.entity.ServiceEntity;
import com.java.vetclinic.service.ServiceEntityService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/services")
public class ServiceEntityController {

    private final ServiceEntityService serviceEntityService;

    public ServiceEntityController(ServiceEntityService serviceEntityService) {
        this.serviceEntityService = serviceEntityService;
    }

    @GetMapping
    public List<ServiceEntity> getAll() {
        return serviceEntityService.findAll();
    }

    @PostMapping
    public ServiceEntity create(@RequestBody ServiceEntity service) {
        return serviceEntityService.save(service);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        serviceEntityService.delete(id);
    }
}