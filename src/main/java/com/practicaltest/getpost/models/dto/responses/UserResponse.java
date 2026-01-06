package com.practicaltest.getpost.models.dto.responses;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {

    private Long id;
    private String email;
    private String password;
    private String name;
    private String role;
    private String avatar;
    
}
