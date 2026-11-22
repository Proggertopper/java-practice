package com.darkset.MappingCollections;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "name")
    private String name;

    @ManyToOne(fetch = FetchType.LAZY , cascade = CascadeType.ALL)
    @JoinColumn(name = "category_id" , nullable=false)
    private Category category;

    @OneToOne(cascade = CascadeType.PERSIST , fetch = FetchType.LAZY)
    @JoinColumn(name = "details_id" , unique = true)
    private ProductDetails productDetails;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "supplier_products" , catalog = "shop_training" , joinColumns =@JoinColumn(name = "product_id")  , inverseJoinColumns =@JoinColumn(name = "supplier_id") )
    private Set<Supplier> suppliers = new HashSet<>();

    @ElementCollection
    @CollectionTable(name = "tags_of_products" , joinColumns = @JoinColumn(name = "product_id"))
    @Column(name = "message")
    private Set<String> tags = new HashSet<>();

    @ElementCollection
    @CollectionTable(name = "images_of_products" , indexes = @Index(columnList = "list_index"), joinColumns = @JoinColumn(name = "product_id"))
    @Column(name = "message")
    private List<String> images = new ArrayList<>();

    @ElementCollection
    @CollectionTable(name = "attributes_of_products" , joinColumns = @JoinColumn(name = "product_id"))
    @MapKeyColumn(name = "key")
    @Column(name = "message")
    private Map<String , String> attributes = new HashMap<>();

    @Column(name = "price")
    private BigDecimal price;

    @Column(name = "stock")
    private int stock;

    @Column(name = "created_at")
    @CreationTimestamp
    private LocalDateTime createdAt;

    @Column(name = "discount_percent")
    private double discountPercent;
}
