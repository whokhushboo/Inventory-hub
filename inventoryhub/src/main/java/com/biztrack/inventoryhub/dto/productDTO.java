package com.biztrack.inventoryhub.dto;

import com.biztrack.inventoryhub.ProductStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class productDTO {

    @NotNull(message = "Product name is required")
    @Size(max = 100)
    private String productName;

    @NotNull(message = "Category ID is required")
    private Integer categoryId;

    @NotNull(message = "Warehouse ID is required")
    private Integer warehouseId;

    private Integer quantity;

    private Double price;

    private ProductStatus productStatus;
    
    }

