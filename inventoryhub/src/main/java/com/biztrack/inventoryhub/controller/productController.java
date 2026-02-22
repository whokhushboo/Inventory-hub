package com.biztrack.inventoryhub.controller;

import com.biztrack.inventoryhub.dto.productDTO;
import com.biztrack.inventoryhub.entity.Product;
import com.biztrack.inventoryhub.service.ProductService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class productController {

    private final ProductService productService;

    public productController(ProductService productService) {
        this.productService = productService;
    }

    // GET all products
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(productService.findAll());
    }

    @PostMapping("/{categoryId}")
    public ResponseEntity<List<Product>> createProducts(
            @PathVariable Integer categoryId,
            @RequestBody List<productDTO> dtos) {

        List<Product> saved = productService.save(dtos, categoryId);
        return ResponseEntity.ok(saved);
    }


    // SEARCH product
    @GetMapping("/search")
    public ResponseEntity<List<Product>> searchProduct(
            @RequestParam(name = "products") String searchKey) {

        return ResponseEntity.ok(productService.search(searchKey));
    }

    // UPDATE product
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(
            @PathVariable Integer id,
            @RequestBody productDTO dto) {

        return ResponseEntity.ok(productService.update(dto, id));
    }

    // DELETE product
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Integer id) {
        productService.delete(id);
        return ResponseEntity.ok("Product deleted successfully!");
    }

    // DELETE all products
    @DeleteMapping("/all")
    public ResponseEntity<String> deleteAllProducts() {
        productService.deleteAll();
        return ResponseEntity.ok("All products deleted successfully!");
    }
}
