package com.example.demo.Controller;

import com.example.demo.Api.ApiResponse;
import com.example.demo.Model.Course;
import com.example.demo.Service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/course")
@RequiredArgsConstructor
public class CourseController {
    private final CourseService courseService;

    @GetMapping("/display")
    public ResponseEntity<?> getCourses(){
        return ResponseEntity.status(200).body(courseService.getCourses());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addCourse(@RequestBody@Valid Course course, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        if (courseService.addCourse(course)) {
            return ResponseEntity.status(200).body(new ApiResponse("A new course has been added successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("There is already a course with the same title."));
    }

    @PutMapping("/update/{title}")
    public ResponseEntity<?> updateCourse(@PathVariable String title, @RequestBody@Valid Course course, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        if (courseService.updateCourse(title, course)) {
            return ResponseEntity.status(200).body(new ApiResponse("Course data has been updated successfully."));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Course not found."));
    }

    @DeleteMapping("/delete/{title}")
    public ResponseEntity<?> deleteCourse(@PathVariable String title){
        if (courseService.deleteCourse(title)) {
            return ResponseEntity.status(200).body(new ApiResponse("Course has been deleted successfully."));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Course not found."));
    }

    @GetMapping("/get-by-title/{title}")
    public ResponseEntity<?> getCourseByTitle(@PathVariable String title){
        if (courseService.getCourseByTitle(title) == null) {
            return ResponseEntity.status(400).body(new ApiResponse("Course not found."));
        }
        return ResponseEntity.status(200).body(courseService.getCourseByTitle(title));
    }

    @GetMapping("/get-by-weekday/{weekday}")
    public ResponseEntity<?> getCoursesByWeekdays(@PathVariable String weekday){
        if (courseService.getCoursesByWeekday(weekday).isEmpty()) {
            return ResponseEntity.status(200).body(new ApiResponse("There are no courses registered on '"+weekday+"' yet."));
        }
        return ResponseEntity.status(200).body(courseService.getCoursesByWeekday(weekday));
    }

    @GetMapping("/get-by-attendance-range/{min}/{max}")
    public ResponseEntity<?> getCoursesByAttendanceRange(@PathVariable int min, @PathVariable int max){
        if (min > max){
            return ResponseEntity.status(400).body(new ApiResponse("The minimum attendance should be less than maximum attendance."));
        }
        if (min < 1){
            return ResponseEntity.status(400).body(new ApiResponse("The minimum attendance must be 1 or more."));
        }
        if (max > 30){
            return ResponseEntity.status(400).body(new ApiResponse("The maximum attendance must be 30 or less."));
        }
        if (courseService.getCoursesByAttendanceRange(min, max).isEmpty()){
            return ResponseEntity.status(200).body(new ApiResponse("There are no courses within attendance range."));
        }
        return ResponseEntity.status(200).body(courseService.getCoursesByAttendanceRange(min, max));
    }

    @GetMapping("/schedule")
    public ResponseEntity<?> getSchedule(){
        return ResponseEntity.status(200).body(courseService.getCoursesInScheduleForm());
    }

    @GetMapping("/classrooms-for-course/{title}")
    public ResponseEntity<?> getClassroomsForCourse(@PathVariable String title){
        if (courseService.getCourseByTitle(title) != null) {
            if (courseService.getClassroomsForCourse(title).isEmpty()){
                return ResponseEntity.status(200).body(new ApiResponse("There are no classrooms can accommodate course's."));
            }
            return ResponseEntity.status(200).body(courseService.getClassroomsForCourse(title));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Course not found."));
    }

    @GetMapping("/get-courses-have-classrom")
    public ResponseEntity<?> getCoursesHaveClassroom(){
        if (courseService.getCoursesHaveClassroom().isEmpty()) {
            return ResponseEntity.status(200).body(new ApiResponse("There are no courses that have designated classroom."));
        }
        return ResponseEntity.status(200).body(courseService.getCoursesHaveClassroom());
    }

}
