package com.practicaltest.getpost.models.entity;

import java.util.List;

// import jakarta.persistence.*;
import lombok.*;

// @Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    // @Id
    private Long id;
    private String title;
    private String slug;
    private String price;

    // @Column(length = 1000)
    private String description;

    // @ManyToOne(cascade = CascadeType.ALL)
    // @JoinColumn(name = "category_id")
    private Category category;
    
    // @ElementCollection
    // @CollectionTable(
    //     name = "product_images",
    //     joinColumns = @JoinColumn(name = "product_id")
    // )
    // @Column(name = "image_url")
    private List<String> images;
}
