package com.example.demo.Service;

import com.example.demo.Model.Classroom;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Objects;

@Service
public class ClassroomService {
    ArrayList<Classroom> classrooms = new ArrayList<>();

    public ArrayList<Classroom> getClassrooms(){
        return classrooms;
    }

    public boolean addClassroom(Classroom newClassroom){
        for (Classroom Classroom: classrooms){
            if (Objects.equals(Classroom.getRoomNumber(), newClassroom.getRoomNumber())){
                return false;
            }
        }
        classrooms.add(newClassroom);
        return true;
    }

    public boolean updateClassroom(String roomNumber, Classroom newClassroom){
        for (Classroom Classroom: classrooms){
            if (Classroom.getRoomNumber().equalsIgnoreCase(roomNumber)){
                Classroom.setCapacity(newClassroom.getCapacity());
                return true;
            }
        }
        return false;
    }

    public boolean deleteClassroom(String roomNumber){
        for (int i = 0; i < classrooms.size(); i++){
            if (classrooms.get(i).getRoomNumber().equalsIgnoreCase(roomNumber)){
                classrooms.remove(i);
                return true;
            }
        }
        return false;
    }

    public Classroom getClassroomByRoomNumber(String roomNumber){
        for (Classroom classroom: classrooms){
            if (classroom.getRoomNumber().equalsIgnoreCase(roomNumber)){
                return classroom;
            }
        }
        return null;
    }

    public ArrayList<Classroom> getClassroomsHaveCapacity(int capacity){
        ArrayList<Classroom> classroomsHaveCapacity = new ArrayList<>();
        for (Classroom classroom: classrooms){
            if (classroom.getCapacity() >= capacity){
                classroomsHaveCapacity.add(classroom);
            }
        }
        return classroomsHaveCapacity;
    }

    public void reserveClassrooms(){
        CourseService courseService = new CourseService();
        courseService.getCoursesHaveClassroomAvailability();
    }

    public ArrayList<Classroom> getClassroomsReserved(){
        ArrayList<Classroom> classroomsReserved = new ArrayList<>();
        for (Classroom classroom: classrooms){
            if (!classroom.getDaysReserved().isEmpty()){
                classroomsReserved.add(classroom);
            }
        }
        return classroomsReserved;
    }

    public ArrayList<Classroom> getClassroomsReservedInWeekday(String weekday){
        ArrayList<Classroom> classroomsReservedInWeekday = new ArrayList<>();
        for (Classroom classroom: classrooms){
            if (classroom.getDaysReserved().contains(weekday)){
                classroomsReservedInWeekday.add(classroom);
            }
        }
        return classroomsReservedInWeekday;
    }



}
