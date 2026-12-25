package com.example.demo.Service;

import com.example.demo.Model.Classroom;
import lombok.Getter;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Objects;

@Service
public class ClassroomService {
    @Getter
    ArrayList<Classroom> classrooms = new ArrayList<>();

    public boolean addClassroom(Classroom newClassroom){
        for (Classroom classroom: classrooms){
            if (Objects.equals(classroom.getRoomNumber(), newClassroom.getRoomNumber())){
                return false;
            }
        }
        classrooms.add(newClassroom);
        return true;
    }

    public boolean updateClassroom(String roomNumber, Classroom newClassroom){
        for (Classroom classroom: classrooms){
            if (classroom.getRoomNumber().equals(roomNumber)){
                classroom.setCapacity(newClassroom.getCapacity());
                classroom.setDaysReserved(newClassroom.getDaysReserved());
                return true;
            }
        }
        return false;
    }

    public boolean deleteClassroom(String roomNumber){
        for (int i = 0; i < classrooms.size(); i++){
            if (classrooms.get(i).getRoomNumber().equals(roomNumber)){
                classrooms.remove(i);
                return true;
            }
        }
        return false;
    }

    public Classroom getClassroomByRoomNumber(String roomNumber){
        for (Classroom classroom: classrooms){
            if (classroom.getRoomNumber().equals(roomNumber)){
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

    public ArrayList<Classroom> getClassroomsReserved(){
        reserveClassrooms();
        ArrayList<Classroom> classroomsReserved = new ArrayList<>();
        for (Classroom classroom: classrooms){
            if (!classroom.getDaysReserved().isEmpty()){
                classroomsReserved.add(classroom);
            }
        }
        return classroomsReserved;
    }

    public ArrayList<Classroom> getClassroomsReservedOnWeekday(String weekday){
        ArrayList<Classroom> classroomsReservedInWeekday = new ArrayList<>();
        for (Classroom classroom: classrooms){
            if (classroom.getDaysReserved().contains(weekday)){
                classroomsReservedInWeekday.add(classroom);
            }
        }
        return classroomsReservedInWeekday;
    }

    public void sortClassroomByCapacity(){
        ArrayList<Classroom> classroomsSort = new ArrayList<>();
        for (int i= 0; i < classrooms.size(); i++) {
            Classroom minCapacity = classrooms.get(0);
            int j=1;
            while ( j < classrooms.size()) {
                if (classrooms.get(j).getCapacity() < minCapacity.getCapacity()){
                    minCapacity = classrooms.get(j);
                }
                j++;
            }
            classroomsSort.add(minCapacity);
            classrooms.remove(minCapacity);
        }
        classrooms = classroomsSort;
    }

    private void reserveClassrooms(){
        CourseService courseService = new CourseService();
        courseService.getCoursesHaveClassroom();
    }

    public void resetReservedDays(){
        for (Classroom classroom: classrooms){
            classroom.setDaysReserved("");
        }
    }

}
