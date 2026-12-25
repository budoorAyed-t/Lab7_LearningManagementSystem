package com.example.demo.Controller;

import com.example.demo.Api.ApiResponse;
import com.example.demo.Model.Student;
import com.example.demo.Service.studentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/student")
@RequiredArgsConstructor
public class StudentController {
    private final studentService studentService;

    @GetMapping("/display")
    public ResponseEntity<?> getStudents(){
        return ResponseEntity.status(200).body(studentService.getStudents());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addStudent(@RequestBody@Valid Student student, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        studentService.addStudent(student);
        return ResponseEntity.status(200).body(new ApiResponse("A new student has been added successfully"));
    }

    @PutMapping("/update/{ID}")
    public ResponseEntity<?> updateStudent(@PathVariable int ID, @RequestBody@Valid Student student, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        if (studentService.updateStudent(ID, student)) {
            return ResponseEntity.status(200).body(new ApiResponse("Student data has been updated successfully."));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Student not found."));
    }

    @DeleteMapping("/delete/{ID}")
    public ResponseEntity<?> deleteStudent(@PathVariable int ID){
        if (studentService.deleteStudent(ID)) {
            return ResponseEntity.status(200).body(new ApiResponse("Student has been deleted successfully."));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Student not found."));
    }

    @GetMapping("/search-by-age-group/{min}/{max}")
    public ResponseEntity<?> searchStudentsByAgeGroup(@PathVariable int min, @PathVariable int max){
        if (min > max){
            return ResponseEntity.status(400).body(new ApiResponse("The minimum age should be less than maximum age."));
        }
        if (min < 12){
            return ResponseEntity.status(400).body(new ApiResponse("The minimum age must be 12 years or older."));
        }
        if (max > 80){
            return ResponseEntity.status(400).body(new ApiResponse("The maximum age must be 80 years or younger."));
        }
        return ResponseEntity.status(200).body(studentService.getStudentsByAgeGroup(min, max));
    }

    @GetMapping("/top-ranked-students")
    public ResponseEntity<?> getTopRankedStudents(){
        if (studentService.getTopRankedStudents().isEmpty()){
            return ResponseEntity.status(200).body(new ApiResponse("There are no students with a GPA of '4.50' or higher."));
        }
        return ResponseEntity.status(200).body(studentService.getTopRankedStudents());
    }

}
