package com.java.vetclinic.service;

import com.java.vetclinic.entity.ServiceEntity;
import com.java.vetclinic.repository.ServiceEntityRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceEntityService {

    private final ServiceEntityRepository serviceEntityRepository;

    public ServiceEntityService(ServiceEntityRepository serviceEntityRepository) {
        this.serviceEntityRepository = serviceEntityRepository;
    }

    public List<ServiceEntity> findAll() {
        return serviceEntityRepository.findAll();
    }

    public ServiceEntity save(ServiceEntity service) {
        return serviceEntityRepository.save(service);
    }

    public void delete(Long id) {
        serviceEntityRepository.deleteById(id);
    }
}