package com.biztrack.inventoryhub.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class categoryDTO {

    @NotNull(message = "Category name is required")
    @Size(max = 100)
    private String categoryName;

    private String description;

//    @NotNull(message = "Warehouse ID is required")
    private Integer warehouseId;

}
