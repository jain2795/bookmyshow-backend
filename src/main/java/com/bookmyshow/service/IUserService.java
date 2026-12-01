package com.bookmyshow.service;

import com.bookmyshow.dto.request.UserRequest;
import com.bookmyshow.dto.response.UserResponse;

import java.util.List;

public interface IUserService {

    UserResponse addUser(UserRequest userRequest);

    UserResponse getUserById(Long userId);

    List<UserResponse> getUsers();
}
