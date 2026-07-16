package com.aman.registration.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChangePassword {


    @NotBlank(message = "Old Password is Required")
    private String oldPassword;

    @NotBlank(message = "New Password is Required")
    @Size(min = 10, max = 30, message = "New Password must be between 10 and 30 characters")
    @Pattern(
        regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[!@#$%^&*()_+]).*$",
        message = "Password must contain atleast One uppercase-alphabet and one lowercase-alphabet, One digit and one special charecter"
    )
    private String newPassword;

    @NotBlank(message = "Confirm New Password")
    private String confirmPassword;
}
