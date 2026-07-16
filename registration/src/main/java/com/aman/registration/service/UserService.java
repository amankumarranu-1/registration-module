package com.aman.registration.service;



import java.util.Map;

import com.aman.registration.dto.MatchDetails;
import com.aman.registration.dto.UserRegistrationRequest;
import com.aman.registration.exception.DataMissMatchException;
import com.aman.registration.exception.InvalidPasswordException;

public interface UserService {

    Map<String, Object> register(UserRegistrationRequest request);
    Map<String, Object> matchDetails(MatchDetails request) throws DataMissMatchException,IllegalArgumentException;

    Map<String, Object> changePassword(String username, String oldPassword,String newPassword)throws InvalidPasswordException;

    Map<String, Object> checkUsernameAvailability(String username);
}
