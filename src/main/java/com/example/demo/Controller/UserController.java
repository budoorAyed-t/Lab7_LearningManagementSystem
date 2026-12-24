package com.example.demo.Controller;

import com.example.demo.Api.ApiResponse;
import com.example.demo.Model.User;
import com.example.demo.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping("/display")
    public ResponseEntity<?> getUsers(){
        return ResponseEntity.status(200).body(userService.getUsers());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addUser(@RequestBody@Valid User user, Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        userService.addUser(user);
        return ResponseEntity.status(200).body(new ApiResponse("A new user has been added successfully"));
    }

    @PutMapping("/update/{index}")
    public ResponseEntity<?> updateUser(@PathVariable int index, @RequestBody@Valid User user, Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        userService.updateUser(index, user);
        return ResponseEntity.status(200).body(new ApiResponse("User data has been updated successfully."));
    }

    @DeleteMapping("/delete/{index}")
    public ResponseEntity<?> deleteUser(@PathVariable int index){
        userService.deleteUser(index);
        return ResponseEntity.status(200).body(new ApiResponse("User data has been deleted successfully."));
    }

    @GetMapping("/search-by-age-range/{min}/{max}")
    public ResponseEntity<?> searchUsersByAgeRange(@PathVariable int min, @PathVariable int max){
        if (min > max){
            return ResponseEntity.status(400).body(new ApiResponse("The minimum age should be less than maximum age."));
        }
        if (min < 12){
            return ResponseEntity.status(400).body(new ApiResponse("The minimum age must be 12 years or older."));
        }
        if (max > 80){
            return ResponseEntity.status(400).body(new ApiResponse("The maximum age must be 80 years or younger."));
        }
        return ResponseEntity.status(200).body(userService.searchUsersByAgeRange(min, max));
    }


}
