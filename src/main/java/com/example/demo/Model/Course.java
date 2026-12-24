package com.example.demo.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalTime;

@Data
@AllArgsConstructor
public class Course {
    @NotEmpty(message = "Title field cannot be empty.")
    @Size(min = 4, max = 30, message = "Title length must be between 4 to 30 characters.")
    @Pattern(regexp = "^[A-Za-z ]*$", message = "Title can only contains letters.")
    private String title;
    @NotEmpty(message = "Pupils number cannot be empty")
    @Min(value = 0, message = "Pupils number must be 0 or above.")
    @Max(value = 30, message = "Pupils number cannot exceeds 30.")
    private int pupilsNumber;
    @NotEmpty(message = "Weekday field cannot be empty.")
    @Pattern(regexp = "((?i)sunday(?-i))|((?i)monday(?-i))|((?i)tuesday(?-i))|((?i)wednesday(?-i))|((?i)thursday(?-i))",
            message = "Weekday accepts only the working week days: Sunday, Monday, Tuesday, Wednesday, and Thursday.")
    private String weekday;
}
