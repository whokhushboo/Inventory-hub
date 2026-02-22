package com.biztrack.inventoryhub.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "warehouse")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Warehouse {
    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    @Column(name="warehouse_id")
    private Integer warehouseId;

    @Column(name = "warehouse_name",nullable=false,length=100)
    private String warehouseName;

    @Column(name="location",length=255)
    private String location;

    @Column(name="created_at",updatable = false)
    private LocalDateTime createdAt;

    @Column(name="phone_number",nullable=false)
    private String phoneNumber;

    @OneToMany(mappedBy = "warehouse" , fetch = FetchType.LAZY)
    private List<Product> products;

    @OneToMany(mappedBy = "warehouse" , fetch = FetchType.LAZY)
    private List<Product> categories;

    public void setProducts(Integer noOfProducts) {

    }
}
