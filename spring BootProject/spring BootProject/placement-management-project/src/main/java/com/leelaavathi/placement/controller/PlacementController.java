package com.leelaavathi.placement.controller;

import com.leelaavathi.placement.entity.Placement;
import com.leelaavathi.placement.service.PlacementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/placements")
@CrossOrigin(origins = "*")
public class PlacementController {

    private final PlacementService service;

    @Autowired
    public PlacementController(PlacementService service) {
        this.service = service;
    }

    // GET all
    @GetMapping
    public ResponseEntity<List<Placement>> getAll() {
        List<Placement> list = service.findAll();
        return ResponseEntity.ok(list);
    }

    // GET by id
    @GetMapping("/{id}")
    public ResponseEntity<Placement> getById(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // POST create
    @PostMapping
    public ResponseEntity<Placement> create(@RequestBody Placement placement) {
        Placement saved = service.save(placement);
        return ResponseEntity.created(URI.create("/api/placements/" + saved.getId())).body(saved);
    }

    // PUT update
    @PutMapping("/{id}")
    public ResponseEntity<Placement> update(@PathVariable Long id, @RequestBody Placement placement) {
        Placement updated = service.update(id, placement);
        return ResponseEntity.ok(updated);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
