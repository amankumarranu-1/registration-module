package com.aman.registration.service;



import java.util.Map;

import com.aman.registration.dto.UserRegistrationRequest;

public interface UserService {

    Map<String, Object> register(UserRegistrationRequest request);

    Map<String, Object> changePassword(String username, String newPassword);

    Map<String, Object> checkUsernameAvailability(String username);
}
