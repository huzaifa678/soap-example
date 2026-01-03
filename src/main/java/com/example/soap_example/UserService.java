package com.example.soap_example;

import com.example.soap_example.generated.*;
import org.springframework.stereotype.Service;


@Service
public class UserService {

    public RegisterUserResponse register(RegisterUserRequest request) {

        RegisterUserResponse response = new RegisterUserResponse();
        response.setStatus("SUCCESS");
        response.setMessage("User registered");

        return response;
    }

    public GetUserResponse getUser(GetUserRequest request) {

        GetUserResponse getUserData = new GetUserResponse();
        return getUserData;
    }
}
