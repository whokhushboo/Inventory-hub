package com.biztrack.inventoryhub.service;

import com.biztrack.inventoryhub.dto.warehouseDTO;
import com.biztrack.inventoryhub.entity.Warehouse;
import com.biztrack.inventoryhub.exception.CustomException;
import com.biztrack.inventoryhub.exception.ErrorCode;
import com.biztrack.inventoryhub.repository.WarehouseRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class WarehouseServiceImpl implements WarehouseService {

    private final WarehouseRepository repository;

    public WarehouseServiceImpl(WarehouseRepository repository) {
        this.repository = repository;
    }

    @Override
    public Warehouse update(warehouseDTO dto, Integer warehouseId) {

        Warehouse existing = repository.findById(warehouseId)
                .orElseThrow(() ->
                        new CustomException(
                                ErrorCode.WAREHOUSE_NOT_FOUND,
                                "Warehouse with warehouseId " + warehouseId + " not found"
                        )
                );

        existing.setWarehouseName(dto.getWarehouseName());
        existing.setLocation(dto.getLocation());
        existing.setPhoneNumber(dto.getPhoneNumber());
        return repository.save(existing);
    }

    @Override
    public List<Warehouse> save(List<warehouseDTO> warehouseDTOs) {

        List<Warehouse> list = new ArrayList<>();

        for (warehouseDTO dto : warehouseDTOs) {
            Warehouse wh = new Warehouse();
            wh.setWarehouseName(dto.getWarehouseName());
            wh.setLocation(dto.getLocation());
            wh.setPhoneNumber(dto.getPhoneNumber());
            wh.setCreatedAt(LocalDateTime.now());
            list.add(wh);
        }

        return repository.saveAll(list);
    }

    @Override
    public List<warehouseDTO> findAll() {
        return repository.findAll().stream().map(warehouse -> setEntityInDto(warehouse)).collect(Collectors.toList());
    }

    @Override
    public Warehouse findById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new CustomException(
                                ErrorCode.WAREHOUSE_NOT_FOUND,
                                "Warehouse with id " + id + " not found"
                        )
                );
    }

    @Override
    public void delete(Integer id) {

        if (!repository.existsById(id)) {
            throw new CustomException(
                    ErrorCode.WAREHOUSE_NOT_FOUND,
                    "Warehouse with id " + id + " not found"
            );
        }

        repository.deleteById(id);
    }

    private warehouseDTO setEntityInDto(Warehouse warehouse){
        warehouseDTO warehouseDTO=new warehouseDTO();
        warehouseDTO.setWarehouseId(warehouse.getWarehouseId());
        warehouseDTO.setWarehouseName(warehouse.getWarehouseName());
        warehouseDTO.setLocation(warehouse.getLocation());
        warehouseDTO.setPhoneNumber(warehouse.getPhoneNumber());
        warehouseDTO.setCreatedAt(warehouse.getCreatedAt());
        warehouseDTO.setNoOfProducts(warehouse.getProducts().size());
        warehouseDTO.setNoOfCategories(warehouse.getCategories().size());

        return  warehouseDTO;
    }

}
