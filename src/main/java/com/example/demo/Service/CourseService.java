package com.example.demo.Service;

import com.example.demo.Model.Classroom;
import com.example.demo.Model.Course;
import lombok.Getter;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CourseService {
    private final ClassroomService classroomService = new ClassroomService();
    @Getter
    ArrayList<Course> courses = new ArrayList<>();

    public boolean addCourse(Course newCourse){
        for (Course course: courses){
            if (course.getTitle().equalsIgnoreCase(newCourse.getTitle())){
                return false;
            }
        }
        courses.add(newCourse);
        return true;
    }

    public boolean updateCourse(String title, Course updatedCourse){
        for (Course course: courses){
            if (course.getTitle().equalsIgnoreCase(title)){
                course.setAttendance(updatedCourse.getAttendance());
                course.setWeekday(updatedCourse.getWeekday());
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

    public ArrayList<Course> getCoursesByAttendanceRange(int min, int max){
        ArrayList<Course> coursesInRange = new ArrayList<>();
        for (Course course: courses){
            if (course.getAttendance() >= min && course.getAttendance() <= max){
                coursesInRange.add(course);
            }
        }
        return coursesInRange;
    }

    public StringBuilder getCoursesInScheduleForm(){
        String[] weekdays = new String[5];
        weekdays[0] = "Sunday: "; weekdays[1] = "Monday: "; weekdays[2] = "Tuesday: "; weekdays[3] = "Wednesday: "; weekdays[4] = "Thursday: ";
        StringBuilder schedule = new StringBuilder();
        for (Course course: courses){
            switch (course.getWeekday().toLowerCase()){
                case "sunday":
                    weekdays[0] += course.getTitle()+", ";
                    break;
                case "monday":
                    weekdays[1] += course.getTitle()+", ";
                    break;
                case "tuesday":
                    weekdays[2] += course.getTitle()+", ";
                    break;
                case "wednesday":
                    weekdays[3] += course.getTitle()+", ";
                    break;
                case "thursday":
                    weekdays[4] += course.getTitle()+", ";
                    break;
            }
        }
        for (String weekday: weekdays){
            schedule.append("\n").append(weekday);
        }
        return schedule;
    }

    public ArrayList<Classroom> getClassroomsForCourse(String title){
        if (getCourseByTitle(title) == null){
            return null;
        }
        return classroomService.getClassroomsHaveCapacity(getCourseByTitle(title).getAttendance());
    }

    // return courses that have an available classroom.
    // classroom capacity should be more than courses attendance, and not reserved for the same weekday.
    public ArrayList<Course> getCoursesHaveClassroom(){
        ArrayList<Course> coursesHaveClassroom = new ArrayList<>();
        sortCourseByAttendance();
        classroomService.sortClassroomByCapacity();
        classroomService.resetReservedDays(); //reset reserved days, so rearrange courses restarted if more classroom has been added.
        for (Course course: courses){
            for (Classroom classroom : classroomService.getClassrooms()) { //reset reserved days, so rearrange courses restarted if more classroom has been added.
                if (classroom.getCapacity() >= course.getAttendance()) {
                    if (!classroom.getDaysReserved().contains(course.getWeekday())) {
                        coursesHaveClassroom.add(course);
                        classroom.setDaysReserved(classroom.getDaysReserved() + ", " + course.getWeekday());
                        break;
                    }
                }
            }
        }
        return coursesHaveClassroom;
    }

    public void sortCourseByAttendance(){
        ArrayList<Course> coursesSort = new ArrayList<>();
        for (int i= 0; i < courses.size(); i++) {
            Course minAttendance = courses.get(0);
            int j=1;
            while ( j < courses.size()) {
                if (courses.get(j).getAttendance() < minAttendance.getAttendance()){
                    minAttendance = courses.get(j);
                }
                j++;
            }
            coursesSort.add(minAttendance);
            courses.remove(minAttendance);
        }
        courses = coursesSort;
    }
}

