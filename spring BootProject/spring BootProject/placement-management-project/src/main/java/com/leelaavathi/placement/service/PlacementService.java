package com.leelaavathi.placement.service;

import com.leelaavathi.placement.entity.Placement;
import com.leelaavathi.placement.repository.PlacementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PlacementService {

    private final PlacementRepository repository;

    @Autowired
    public PlacementService(PlacementRepository repository) {
        this.repository = repository;
    }

    public List<Placement> findAll() {
        return repository.findAll();
    }

    public Optional<Placement> findById(Long id) {
        return repository.findById(id);
    }

    public Placement save(Placement placement) {
        placement.setId(null); // ensure creation
        return repository.save(placement);
    }

    public Placement update(Long id, Placement placement) {
        return repository.findById(id).map(existing -> {
            existing.setName(placement.getName());
            existing.setEmail(placement.getEmail());
            existing.setPhone(placement.getPhone());
            existing.setCollege(placement.getCollege());
            existing.setBranch(placement.getBranch());
            existing.setYear(placement.getYear());
            existing.setStatus(placement.getStatus());
            return repository.save(existing);
        }).orElseGet(() -> {
            placement.setId(id);
            return repository.save(placement);
        });
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
