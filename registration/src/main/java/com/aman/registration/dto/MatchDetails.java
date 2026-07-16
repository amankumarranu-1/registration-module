package com.aman.registration.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MatchDetails {
    private String name;

    private Integer age;

    private String address;

    private String phoneNumber;
    @NotBlank(message = "Username is Required")
    private String username;

    private String email;

    @NotBlank(message = "Password is Required")
    private String password;
}
