package com.biztrack.inventoryhub.service;

import com.biztrack.inventoryhub.dto.productDTO;
import com.biztrack.inventoryhub.entity.Product;

import java.util.List;

public interface ProductService {

    Product save(Product product);

    List<Product> save(List<productDTO> dtos, Integer warehouseId);

    List<Product> findAll();

    Product update(productDTO dto, Integer id);

    Product findById(Integer id);

    void delete(Integer id);

    void deleteAll();


//    List<product> search();

    List<Product> search(String productName);
}
