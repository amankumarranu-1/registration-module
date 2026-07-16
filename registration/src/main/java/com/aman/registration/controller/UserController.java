package com.aman.registration.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import java.util.Map;

import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.aman.registration.dto.ChangePassword;
import com.aman.registration.dto.MatchDetails;
import com.aman.registration.dto.UserRegistrationRequest;
import com.aman.registration.exception.DataMissMatchException;
import com.aman.registration.exception.InvalidPasswordException;
import com.aman.registration.service.UserService;

@Validated
@RestController
@RequestMapping("/api")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody @Valid UserRegistrationRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.register(request));
    }
    @PostMapping("/match-details")
    public ResponseEntity<?> matchDetails(@RequestBody MatchDetails request) {
        try{
        return ResponseEntity.status(HttpStatus.FOUND).body(userService.matchDetails(request));
        }catch (IllegalArgumentException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", ex.getMessage()));
        }catch (DataMissMatchException ex) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("message", ex.getMessage()));
        }
    }

    @PutMapping("/change-password")
    public ResponseEntity<?> changePassword(
            @RequestParam @NotBlank(message = "username is required") String username,
            @RequestBody @Valid ChangePassword request) {
        try {
            if(!request.getNewPassword().equals(request.getConfirmPassword()))
                throw new InvalidPasswordException("New Password and Confirm New password did not Match");
            if(request.getNewPassword().equals(request.getOldPassword()))
                throw new InvalidPasswordException("You Entered Old Password same as New password which can not be same");
            return ResponseEntity.ok(userService.changePassword(username,request.getOldPassword() ,request.getNewPassword()));
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", ex.getMessage()));
        }
    }

    @GetMapping("/check-username")
    public ResponseEntity<?> checkUsernameAvailability(@RequestParam @NotBlank(message = "username is required") String username) {
        return ResponseEntity.ok(userService.checkUsernameAvailability(username));
    }
}
