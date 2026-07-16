package com.aman.registration.service.impl;

import com.aman.registration.dto.MatchDetails;
import com.aman.registration.dto.UserRegistrationRequest;
import com.aman.registration.entity.UserEntity;
import com.aman.registration.repository.UserRepository;
import com.aman.registration.service.UserService;
import java.util.Map;
import java.util.UUID;
import org.springframework.stereotype.Service;

import com.aman.registration.exception.DataMissMatchException;
import com.aman.registration.exception.InvalidPasswordException;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public Map<String, Object> register(UserRegistrationRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email is already taken/used, please login");
        }
        if (userRepository.existsByPhoneNumber(request.getPhoneNumber())) {
            throw new IllegalArgumentException("Phone number is already taken/used, please login");
        }
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new IllegalArgumentException("Username is already taken/used, please login");
        }

        String[] parts = splitName(request.getName());
        String firstName = parts[0];
        String middleName = parts[2].isBlank()||parts[2].isEmpty()?"":parts[1];
        String lastName = parts[2].isBlank()||parts[2].isEmpty()?parts[1]:parts[2];
        String generatedPassword = generatePassword();

        UserEntity user = UserEntity.builder()
                .firstName(firstName)
                .middleName(middleName)
                .lastName(lastName)
                .age(request.getAge())
                .address(request.getAddress())
                .phoneNumber(request.getPhoneNumber())
                .username(request.getUsername())
                .email(request.getEmail())
                .password(generatedPassword)
                .build();

        UserEntity savedUser = userRepository.save(user);
        return Map.of(
                "id", savedUser.getId(),
                "firstName", savedUser.getFirstName(),
                "lastName", savedUser.getLastName(),
                "email", savedUser.getEmail(),
                "username", savedUser.getUsername(),
                "generatedPassword", generatedPassword);
    }

    @Override
    public Map<String, Object> changePassword(String username,String oldPassword ,String newPassword) throws InvalidPasswordException {
        UserEntity user = userRepository.findByUsernameIgnoreCase(username)
            .orElseThrow(() -> new IllegalArgumentException("Incorrect Username/Password"));

        if(!user.getPassword().equals(oldPassword)){
            throw new InvalidPasswordException("Incorrect Old password");
        }
        user.setPassword(newPassword);
        userRepository.save(user);
        return Map.of("message", "Password updated successfully");
    }
   @Override
    public Map<String, Object> matchDetails(MatchDetails details) throws DataMissMatchException, IllegalArgumentException {
        UserEntity user = userRepository.findByUsernameIgnoreCase(details.getUsername())
            .orElseThrow(() -> new IllegalArgumentException("Incorrect credentials or user not found."));

        boolean hasPassword = details.getPassword() != null && !details.getPassword().isBlank();
        boolean hasEmail    = details.getEmail() != null && !details.getEmail().isBlank();
        boolean hasPhone    = details.getPhoneNumber() != null && !details.getPhoneNumber().isBlank();

        if (hasPassword) {
            if (!user.getPassword().equals(details.getPassword())) {
                throw new InvalidPasswordException("Incorrect Username/Password");
            }
            return Map.of("message", true, "type", "CREDENTIAL_MATCH");
        }

        if (hasEmail && hasPhone) {
            if (!user.getEmail().equalsIgnoreCase(details.getEmail().trim()) || 
                !user.getPhoneNumber().equals(details.getPhoneNumber().trim())) {
                throw new DataMissMatchException("Incorrect Email/PhoneNumber");
            }
            return Map.of("message", true, "type", "IDENTITY_MATCH");
        }
        throw new IllegalArgumentException("Invalid request payload combination provided for verification.");
    }

    @Override
    public Map<String, Object> checkUsernameAvailability(String username) {
        boolean available = !userRepository.existsByUsername(username);
        return Map.of("available", available);
    }

    private String[] splitName(String fullName) {
        if (fullName == null || fullName.trim().isEmpty()) {
            return new String[] {"", "", ""};
        }

        String trimmed = fullName.trim();
        String[] parts = trimmed.split("\\s+");

        if (parts.length == 1) {
            return new String[] {parts[0], "", ""};
        }

        if (parts.length == 2) {
            return new String[] {parts[0], parts[1], ""};
        }

        String firstName = parts[0];
        String lastName = parts[parts.length - 1];
        String middleName = String.join(" ", java.util.Arrays.copyOfRange(parts, 1, parts.length - 1));

        return new String[] {firstName, middleName, lastName};
    }

    private String generatePassword() {
        return UUID.randomUUID().toString().replace("-", "").substring(0, 10);
    }
}
