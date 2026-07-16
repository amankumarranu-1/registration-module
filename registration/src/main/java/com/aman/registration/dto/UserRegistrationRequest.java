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
public class UserRegistrationRequest {
    @NotBlank(message = "name is required")
    @Size(min = 3, max = 100, message = "name must be between 3 and 100 characters")
    private String name;

    @NotNull(message = "age is required")
    @Min(value = 18, message = "age must be at least 18")
    @Max(value = 120, message = "age must be at most 120")
    private Integer age;

    @NotBlank(message = "address is required")
    @Size(max = 200, message = "address must not exceed 200 characters")
    private String address;

    @NotBlank(message = "phoneNumber is required")
    @Size(min = 10, max = 15, message = "phoneNumber must be between 10 and 15 characters")
    private String phoneNumber;

    @NotBlank(message = "username is required")
    @Size(min = 3, max = 30, message = "username must be between 3 and 30 characters")
    private String username;

    @NotBlank(message = "email is required")
    @Email(message = "email must be valid")
    private String email;
}
