package com.practicaltest.getpost.models.dto.requests;

import java.util.List;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateProductRequest {

    private String title;
    private Integer price;
    private String description;
    private Long categoryId;
    private List<String> images;
}
