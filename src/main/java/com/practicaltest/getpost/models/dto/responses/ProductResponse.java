package com.practicaltest.getpost.models.dto.responses;

import java.util.List;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponse {

    private Long id;
    private String title;
    private String slug;
    private Integer price;
    private String description;
    private Object category;
    private List<String> images;
    
}
