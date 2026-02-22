package com.biztrack.inventoryhub.service;

import com.biztrack.inventoryhub.dto.categoryDTO;
import com.biztrack.inventoryhub.entity.Category;
import com.biztrack.inventoryhub.entity.Warehouse;
import com.biztrack.inventoryhub.exception.CustomException;
import com.biztrack.inventoryhub.exception.ErrorCode;
import com.biztrack.inventoryhub.repository.CategoryRepository;
import com.biztrack.inventoryhub.repository.WarehouseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CategoryServiceImpl implements CategoryService {
    @Autowired
    private WarehouseService warehouseService;
    @Autowired
    private CategoryRepository repository;

    @Autowired
    private WarehouseRepository warehouseRepository;

    // CREATE MULTIPLE CATEGORIES
    @Override
    public List<Category> save(List<categoryDTO> dtos, Integer warehouseId) {

        List<Category> list = new ArrayList<>();
        Warehouse warehouse= warehouseService.findById(warehouseId);


        for (categoryDTO dto : dtos) {
            Category cat = new Category();
            cat.setCategoryName(dto.getCategoryName());
            cat.setDescription(dto.getDescription());
            cat.setWarehouse(warehouse);
            list.add(cat);
        }

        return repository.saveAll(list);
    }
    @Override
    public Category update(categoryDTO dto, Integer id) {

        Category existing = repository.findById(id)
                .orElseThrow(() ->
                        new CustomException(
                                ErrorCode.CATEGORY_NOT_FOUND,
                                "Category with id " + id + " not found"
                        )
                );

        existing.setCategoryName(dto.getCategoryName());
        Optional<Warehouse> warehouse = warehouseRepository.findById(dto.getWarehouseId());
        if(warehouse.isEmpty()){
            throw new CustomException(ErrorCode.WAREHOUSE_NOT_FOUND,
                    "Warehouse with id " + dto.getWarehouseId() + " not found");
        }
        existing.setWarehouse(warehouse.get());
        existing.setDescription(dto.getDescription());

        return repository.save(existing);
    }


    // GET ALL
    @Override
    public List<Category> findAll(Integer warehouseID) {
        Warehouse warehouse = warehouseService.findById(warehouseID);
        return repository.findByWarehouse(warehouse);
    }

    // GET BY ID
    @Override
    public Category findById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new CustomException(
                                ErrorCode.CATEGORY_NOT_FOUND,
                                "Category with id " + id + " not found"
                        )
                );
    }

    // DELETE BY ID
    @Override
    public void delete(Integer id) {

        if (!repository.existsById(id)) {
            throw new CustomException(
                    ErrorCode.CATEGORY_NOT_FOUND,
                    "Category with id " + id + " not found"
            );
        }

        repository.deleteById(id);
    }

    // DELETE ALL
    @Override
    public void deleteAll() {
        repository.deleteAll();
    }
}
