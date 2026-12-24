package com.example.demo.Service;

import com.example.demo.Model.Classroom;
import com.example.demo.Model.Course;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CourseService {
    ArrayList<Course> courses = new ArrayList<>();

    public ArrayList<Course> getCourses(){
        return courses;
    }

    public boolean addCourse(Course newCourse){
        for (Course course: courses){
            if (course.getTitle().equalsIgnoreCase(newCourse.getTitle())){
                return false;
            }
        }
        courses.add(newCourse);
        return true;
    }

    public boolean updateCourse(String title, Course newCourse){
        for (Course course: courses){
            if (course.getTitle().equalsIgnoreCase(title)){
                course.setPupilsNumber(newCourse.getPupilsNumber());
                course.setWeekday(newCourse.getWeekday());
                return true;
            }
        }
        return false;
    }

    public boolean deleteCourse(String title){
        for (int i = 0; i < courses.size(); i++){
            if (courses.get(i).getTitle().equalsIgnoreCase(title)){
                courses.remove(i);
                return true;
            }
        }
        return false;
    }

    public Course getCourseByTitle(String title){
        for (Course course: courses){
            if (course.getTitle().equalsIgnoreCase(title)){
                return course;
            }
        }
        return null;
    }

    public ArrayList<Course> getCoursesByWeekday(String weekday){
        ArrayList<Course> coursesByWeekday = new ArrayList<>();
        for (Course course: courses){
            if (course.getWeekday().equalsIgnoreCase(weekday)){
                coursesByWeekday.add(course);
            }
        }
        return coursesByWeekday;
    }

    public ArrayList<Course> getCoursesByPupilsRange(int min, int max){
        ArrayList<Course> coursesInRange = new ArrayList<>();
        for (Course course: courses){
            if (course.getPupilsNumber() >= min && course.getPupilsNumber() <= max){
                coursesInRange.add(course);
            }
        }
        return coursesInRange;
    }

    // return classes that have an available classroom.
    // classroom capacity should be more registered pupils, and not reserved for the same weekday.
    public ArrayList<Course> getCoursesHaveClassroomAvailability(){
        ClassroomService classroomService = new ClassroomService();
        ArrayList<Course> coursesAvailable = new ArrayList<>();
        for (Classroom classroom: classroomService.getClassrooms()){
            classroom.setDaysReserved(""); //reset reserved days, so rearrange courses restarted if more classroom has been added.
            for (Course course: courses){
                if (course.getPupilsNumber() <= classroom.getCapacity()){
                    if (!classroom.getDaysReserved().contains(course.getWeekday())){
                        coursesAvailable.add(course);
                        classroom.setDaysReserved(classroom.getDaysReserved()+course.getWeekday());
                    }
                }
            }
        }
        return coursesAvailable;
    } 
}
