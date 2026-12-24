package com.example.demo.Model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Classroom {
    private String roomNumber;
    private int capacity;
    private String daysReserved;
}
