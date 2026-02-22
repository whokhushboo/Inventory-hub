package com.biztrack.inventoryhub.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class warehouseDTO {

    @NotNull(message = "Warehouse name is required")
    @Size(max = 100)
    private String warehouseName;

    private String location;
    private Integer warehouseId;
    private Integer noOfProducts;
    private Integer noOfCategories;
    @NotBlank(message = "Phone number is required")
    @Pattern(
            regexp = "^(?:\\+91|91)?[6-9]\\d{9}$",
            message = "Invalid phone number"
    )
    private String phoneNumber;
    private LocalDateTime createdAt;
}
