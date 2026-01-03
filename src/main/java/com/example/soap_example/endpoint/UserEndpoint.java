package com.example.soap_example.endpoint;

import com.example.soap_example.UserService;
import com.example.soap_example.generated.RegisterUserRequest;
import com.example.soap_example.generated.RegisterUserResponse;
import com.example.soap_example.generated.GetUserRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import com.example.soap_example.generated.GetUserResponse;

@Endpoint
public class UserEndpoint {

    private static final String NAMESPACE_URI = "http://example.com/userservice";

    @Autowired
    private UserService userService;

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "RegisterUserRequest")
    @ResponsePayload
    public RegisterUserResponse registerUser(@RequestPayload RegisterUserRequest request) {
        return userService.register(request);
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "GetUserRequest")
    @ResponsePayload
    public GetUserResponse getUser(@RequestPayload GetUserRequest request) {
        return userService.getUser(request);
    }
}

