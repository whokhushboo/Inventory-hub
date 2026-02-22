package com.biztrack.inventoryhub.service;
import com.biztrack.inventoryhub.ProductStatus;
import com.biztrack.inventoryhub.dto.productDTO;
import com.biztrack.inventoryhub.entity.Category;
import com.biztrack.inventoryhub.entity.Product;
import com.biztrack.inventoryhub.exception.CustomException;
import com.biztrack.inventoryhub.exception.ErrorCode;
import com.biztrack.inventoryhub.repository.ProductRepository;
import com.biztrack.inventoryhub.repository.WarehouseRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;
    private final CategoryService categoryService;
    private final WarehouseService warehouseService;

    @Autowired
    private WarehouseRepository warehouseRepository;

    public ProductServiceImpl(ProductRepository repository,
                              CategoryService categoryService,
                              WarehouseService warehouseService) {
        this.repository = repository;
        this.categoryService = categoryService;
        this.warehouseService = warehouseService;
    }

    @Override
    public Product save(Product product) {
        return null;
    }

    @Override
    public List<Product> save(List<productDTO> dtos, Integer categoryId) {

        List<Product> products = new ArrayList<>();
        Category category= categoryService.findById(categoryId);

        for (productDTO dto : dtos) {

            Product p = new Product();
            p.setProductName(dto.getProductName());

            // fetch category & warehouse

            p.setQuantity(dto.getQuantity());
            p.setPrice(dto.getPrice());
            if(p.getQuantity() > 0) {
                p.setProductStatus(ProductStatus.AVAILABLE);
            } else {
                p.setProductStatus(ProductStatus.OUT_OF_STOCK);
            }


            products.add(p);
        }

        // save all at once
        log.info("Product Details Saved Successfully");
        return repository.saveAll(products);
    }

    @Override
    public List<Product> findAll() {
        return repository.findAll();
    }

    @Override
    public Product update(productDTO dto, Integer id) {

        Product existing = repository.findById(id)
                .orElseThrow(() ->
                        new CustomException(
                                ErrorCode.PRODUCT_NOT_FOUND,
                                "Product with id " + id + " not found"
                        )
                );

        existing.setProductName(dto.getProductName());
        existing.setCategory(
                categoryService.findById(dto.getCategoryId())
        );
        existing.setWarehouse(
                warehouseService.findById(dto.getWarehouseId())
        );
        existing.setQuantity(dto.getQuantity());
        existing.setPrice(dto.getPrice());

        if(existing.getQuantity() > 0) {
            existing.setProductStatus(ProductStatus.AVAILABLE);
        } else {
            existing.setProductStatus(ProductStatus.OUT_OF_STOCK);
        }
//        /

        return repository.save(existing);
    }

    @Override
    public Product findById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new CustomException(
                                ErrorCode.PRODUCT_NOT_FOUND,
                                "Product with id " + id + " not found"
                        )
                );
    }

    @Override
    public void delete(Integer id) {

        if (!repository.existsById(id)) {
            throw new CustomException(
                    ErrorCode.PRODUCT_NOT_FOUND,
                    "Product with id " + id + " not found"
            );
        }

        repository.deleteById(id);
    }

    @Override
    public void deleteAll() {
        repository.deleteAll();
    }

    @Override
    public List<Product>search(String productName){
        List<Product> product = repository.findByProductNameContainingIgnoreCase(productName);
        return product;
    }
}
