package com.biztrack.inventoryhub.controller;

import com.biztrack.inventoryhub.dto.categoryDTO;
import com.biztrack.inventoryhub.entity.Category;
import com.biztrack.inventoryhub.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class categoryController {

    @Autowired
    private CategoryService categoryService;

    // CREATE

    @PostMapping(consumes = "application/json", produces = "application/json")
    public ResponseEntity<List<Category>> createCategories(@RequestParam(name ="warehouseName") Integer warehouseID,
                                                           @RequestBody @Valid List<categoryDTO> categoryDTOs) {

        return ResponseEntity.ok(
                categoryService.save(categoryDTOs,warehouseID)
        );
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<List<Category>> getAllCategories(@RequestParam(name ="warehouseId") Integer warehouseID){
        List<Category> categories = categoryService.findAll(warehouseID);
        return ResponseEntity.ok(categories);
    }


    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Category> getCategoryById(
            @PathVariable Integer id) {

        return ResponseEntity.ok(categoryService.findById(id));
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Category> updateCategory(
            @PathVariable Integer id,
            @RequestBody @Valid categoryDTO dto) {

        return ResponseEntity.ok(
                categoryService.update(dto, id)
        );
    }


    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCategory(
            @PathVariable Integer id) {

        categoryService.delete(id);
        return ResponseEntity.ok("Category deleted successfully!");
    }
    @DeleteMapping("/all")
    public ResponseEntity<String> deleteAllCategories() {
        categoryService.deleteAll();
        return ResponseEntity.ok("All categories deleted successfully!");
    }

}
