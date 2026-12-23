package com.pluralsight.foodtruck.controllers;

import com.pluralsight.foodtruck.models.MenuItem;
import com.pluralsight.foodtruck.models.Truck;
import com.pluralsight.foodtruck.service.TruckService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

// Receives every request for /trucks and decides the answer.
@RestController
@RequestMapping("/trucks")
@CrossOrigin
public class TruckController {
    private final TruckService truckService;

    public TruckController(TruckService truckService) {
        this.truckService = truckService;
    }

    // GET /trucks
    @GetMapping
    public List<Truck> getAll() {
        return truckService.getAll();
    }

    // GET /trucks/2
    @GetMapping("/{id}")
    public Truck getById(@PathVariable int id) {
        Truck truck = truckService.getById(id);
        if (truck == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No truck with id " + id);
        }
        return truck;
    }

    // GET /trucks/1/menu-items and GET /trucks/1/menu-items?maxPrice=10
    @GetMapping("/{id}/menu-items")
    public List<MenuItem> getMenu(@PathVariable int id,
                                  @RequestParam(required = false) BigDecimal maxPrice) {
        if (truckService.getById(id) == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No truck with id " + id);
        }
        return truckService.getMenu(id, maxPrice);
    }

    // POST /trucks
    @PostMapping
    public ResponseEntity<Truck> create(@RequestBody Truck truck) {
        Truck saved = truckService.create(truck);
        return ResponseEntity.ok(saved);
    }

    // PUT /trucks/2
    @PutMapping("/{id}")
    public Truck update(@PathVariable int id, @RequestBody Truck truck) {
        Truck updated = truckService.update(id, truck);
        if (updated == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No truck with id " + id);
        }
        return updated;
    }

    // DELETE /trucks/2
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        if (truckService.getById(id) == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No truck with id " + id);
        }
        truckService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
