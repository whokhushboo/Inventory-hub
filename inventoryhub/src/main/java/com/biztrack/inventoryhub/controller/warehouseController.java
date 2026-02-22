package com.biztrack.inventoryhub.controller;

import com.biztrack.inventoryhub.dto.warehouseDTO;
import com.biztrack.inventoryhub.entity.Warehouse;
import com.biztrack.inventoryhub.service.WarehouseService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/warehouses")
public class warehouseController {

    @Autowired
    private WarehouseService warehouseService;

    // GET warehouse by ID
    @GetMapping("/{id}")
    public ResponseEntity<Warehouse> getWarehouseById(@PathVariable Integer id) {
        Warehouse wh = warehouseService.findById(id);
        return ResponseEntity.ok(wh);
    }

    // GET all warehouses
    @GetMapping
    public ResponseEntity<List<warehouseDTO>> getAllWarehouses() {
        return ResponseEntity.ok(warehouseService.findAll());
    }

    @PostMapping
    public ResponseEntity<List<Warehouse>> createWarehouses(@RequestBody @Valid List<warehouseDTO> warehouseDTOs) {
        return ResponseEntity.ok(warehouseService.save(warehouseDTOs));
    }

    // PUT update warehouse
    @PutMapping("/{id}")
    public ResponseEntity<Warehouse> updateWarehouse(@PathVariable Integer id,
                                                     @Valid @RequestBody warehouseDTO warehouseDTO) {


        return ResponseEntity.ok(warehouseService.update(warehouseDTO ,id));
    }

    // DELETE warehouse by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteWarehouse(@PathVariable Integer id) {
        warehouseService.delete(id);
        return ResponseEntity.ok("Warehouse deleted successfully!");
    }

}
