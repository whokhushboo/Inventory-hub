package com.biztrack.inventoryhub.repository;

import com.biztrack.inventoryhub.entity.Category;
import com.biztrack.inventoryhub.entity.Warehouse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer> {

    List<Category> findByWarehouse(Warehouse warehouse);
}
