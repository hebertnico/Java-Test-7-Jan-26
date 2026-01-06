package com.practicaltest.getpost.services;

// import java.util.Arrays;
// import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

// import com.practicaltest.getpost.models.dto.responses.UserResponse;

@Service
public class UserService {

    private static final String BASE_URL =
            "https://api.escuelajs.co/api/v1/users";

    private final RestTemplate restTemplate;

    public UserService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    // public List<UserResponse> getAllUsers() {

    //     UserResponse[] usersArray =
    //             restTemplate.getForObject(BASE_URL, UserResponse[].class);

    //     return Arrays.asList(usersArray);
    // }

    public String getAllUsers() {

        String usersResponse =
                restTemplate.getForObject(BASE_URL, String.class);

        System.out.println("Response Body: \n" + usersResponse);

        return usersResponse;
    }
}
