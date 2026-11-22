package com.darkset.MappingCollections;

import jakarta.persistence.*;

@Entity
@Table(name = "product_details", catalog = "shop_db")
public class ProductDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 500)
    private String description;

    @Column(name = "warranty_months")
    private Integer warrantyMonths;

    protected ProductDetails() {
    }

    public ProductDetails(String description, Integer warrantyMonths) {
        this.description = description;
        this.warrantyMonths = warrantyMonths;
    }

    public Integer getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public Integer getWarrantyMonths() {
        return warrantyMonths;
    }
}
