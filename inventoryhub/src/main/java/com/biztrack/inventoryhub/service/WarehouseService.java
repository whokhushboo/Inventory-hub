package com.biztrack.inventoryhub.service;

import com.biztrack.inventoryhub.dto.warehouseDTO;
import com.biztrack.inventoryhub.entity.Warehouse;
import java.util.List;

public interface WarehouseService {

    List<Warehouse> save(List<warehouseDTO> warehouseDTOs);

    Warehouse update(warehouseDTO warehouseDTO , Integer id );

    List<warehouseDTO> findAll();

    //warehouse findById();

    Warehouse findById(Integer id);

    void delete(Integer id);
}
