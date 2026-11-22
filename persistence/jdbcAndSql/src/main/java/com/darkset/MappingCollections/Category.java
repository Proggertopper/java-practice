package com.darkset.MappingCollections;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@NamedQueries({
        @NamedQuery(name = "Category_FindByID" , query = "from Category where id = :id")
})

@Entity
@Table(name = "categories")
public class Category {
    public int getId() {
        return id;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Column(name = "name" , nullable = false)
    private String name;

    @OneToMany(mappedBy = "category" , cascade = CascadeType.ALL , orphanRemoval = true)
    private List<Product> products = new ArrayList<>();

    public Category(String name){
        this.name = name;
    }

    protected Category() {

    }
}
