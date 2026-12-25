package com.example.demo.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Student {
    private int ID;
    @NotEmpty(message = "First name field cannot be empty.")
    @Pattern(regexp = "^[a-zA-Z]$", message = "The first name must contain only letters.")
    private String firstName;
    @NotEmpty(message = "Last name field cannot be empty.")
    @Pattern(regexp = "^[a-zA-Z]$", message = "The last name must contain only letters.")
    private String lastName;
    @NotNull(message = "Age field cannot be empty.")
    @Min(value = 12, message = "User must be at least 12 years old or older.")
    @Max(value = 80, message = "User must be at most 80 years or younger.")
    private int age;
    @NotEmpty(message = "Password field cannot be empty.")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,20}$",
            message = "Password length must be 8 to 20 characters, contain at least 1 uppercase, 1 lowercase, 1 special character and 1 digit.")
    private String password;
    @NotEmpty(message = "Email field cannot be empty.")
    @Pattern(regexp = "^[a-zA-Z][a-zA-Z0-9._-]+@[a-zA-Z]+[.com]$", message = "Email address should be in the format 'user@example.com'.")
    private String email;
    @Min(value = 1, message = "Minimum value of average GPA is '1.00'")
    @Max(value = 5, message = "Maximum value of average GPA is '5.00'")
    private double avrGPA;
}
