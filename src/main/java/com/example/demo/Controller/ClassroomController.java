package com.example.demo.Controller;

import com.example.demo.Api.ApiResponse;
import com.example.demo.Model.Classroom;
import com.example.demo.Service.ClassroomService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/classroom")
@RequiredArgsConstructor
public class ClassroomController {
    private final ClassroomService classroomService;

    @GetMapping("/display")
    public ResponseEntity<?> getClassrooms(){
        return ResponseEntity.status(200).body(classroomService.getClassrooms());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addClassroom(@RequestBody@Valid Classroom classroom, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        if (classroomService.addClassroom(classroom)) {
            return ResponseEntity.status(200).body(new ApiResponse("A new classroom has been added successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("There is already a classroom with the same room number."));
    }

    @PutMapping("/update/{roomNumber}")
    public ResponseEntity<?> updateClassroom(@PathVariable String roomNumber, @RequestBody@Valid Classroom classroom, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        if (classroomService.updateClassroom(roomNumber, classroom)) {
            return ResponseEntity.status(200).body(new ApiResponse("Classroom data has been updated successfully."));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Classroom not found."));
    }

    @DeleteMapping("/delete/{roomNumber}")
    public ResponseEntity<?> deleteClassroom(@PathVariable String roomNumber){
        if (classroomService.deleteClassroom(roomNumber)) {
            return ResponseEntity.status(200).body(new ApiResponse("Classroom has been deleted successfully."));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Classroom not found."));
    }

    @GetMapping("/get-by-roomNumber/{roomNumber}")
    public ResponseEntity<?> getClassroomByRoomNumber(@PathVariable String roomNumber){
        if (classroomService.getClassroomByRoomNumber(roomNumber) == null) {
            return ResponseEntity.status(400).body(new ApiResponse("Classroom not found."));
        }
        return ResponseEntity.status(200).body(classroomService.getClassroomByRoomNumber(roomNumber));
    }

    @GetMapping("/get-reserved/{weekday}")
    public ResponseEntity<?> getClassroomsReserved(){
        if (classroomService.getClassroomsReserved().isEmpty()) {
            return ResponseEntity.status(200).body(new ApiResponse("There are no classrooms reserved yet."));
        }
        return ResponseEntity.status(200).body(classroomService.getClassroomsReserved());
    }

    @GetMapping("/get-reserved-by-weekday/{weekday}")
    public ResponseEntity<?> getClassroomsReservedOnWeekday(@PathVariable String weekday){
        if (classroomService.getClassroomsReservedOnWeekday(weekday).isEmpty()) {
            return ResponseEntity.status(200).body(new ApiResponse("There are no classrooms reserved on '"+weekday+"' yet."));
        }
        return ResponseEntity.status(200).body(classroomService.getClassroomsReservedOnWeekday(weekday));
    }

    @GetMapping("/get-have-capacity/{capacity}")
    public ResponseEntity<?> getClassroomsHaveCapacity(@PathVariable int capacity){
        if (capacity < 4){
            return ResponseEntity.status(400).body(new ApiResponse("The Capacity must be at least 4."));
        }
        if (capacity > 100){
            return ResponseEntity.status(400).body(new ApiResponse("The Capacity must be at most 100."));
        }
        if (classroomService.getClassroomsHaveCapacity(capacity).isEmpty()){
            return ResponseEntity.status(200).body(new ApiResponse("There are no classrooms that can accommodate the required number."));
        }
        return ResponseEntity.status(200).body(classroomService.getClassroomsHaveCapacity(capacity));
    }
}
