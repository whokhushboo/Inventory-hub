package com.biztrack.inventoryhub.service;

import com.biztrack.inventoryhub.dto.categoryDTO;
import com.biztrack.inventoryhub.entity.Category;
import java.util.List;

public interface CategoryService {

    List<Category> save(List<categoryDTO> dtos, Integer warehouseID);

    List<Category> findAll(Integer warehouseID);

    Category findById(Integer id);

    void delete(Integer id);

    void deleteAll();

    Category update(categoryDTO dto, Integer id);



}
