package com.example.demo.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Classroom {
    @NotEmpty(message = "Room number field cannot be empty.")
    @Size(min = 4, max = 4, message = "Room number must consist of exactly 4 digits.")
    @Pattern(regexp = "^[1-9][0-9]*$", message = "Room number can only contains numbers and cannot start with '0'.")
    private String roomNumber;
    @Min(value = 4, message = "Capacity of a classroom must be at least 4.")
    @Max(value = 100, message = "Capacity of a classroom must be at most 100.")
    private int capacity;
    @Pattern(regexp = "^((?i)sunday(?-i))*((?i)monday(?-i))*((?i)tuesday(?-i))*((?i)wednesday(?-i))*((?i)thursday(?-i))*$",
            message = "Reserved days accepts only the working week days: Sunday, Monday, Tuesday, Wednesday, and Thursday.")
    private String daysReserved;
}
