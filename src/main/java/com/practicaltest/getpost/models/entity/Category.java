package com.practicaltest.getpost.models.entity;

// import jakarta.persistence.*;
import lombok.*;

// @Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Category {

    // @Id
    private Long id;
    private String name;
    private String image;
    private String slug;
    
}
