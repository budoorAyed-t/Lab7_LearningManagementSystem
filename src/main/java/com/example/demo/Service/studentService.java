package com.example.demo.Service;

import com.example.demo.Model.Student;
import lombok.Getter;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class studentService {
    @Getter
    ArrayList<Student> students = new ArrayList<>();
    private static int studentsCounter = 1;

    public void addStudent(Student student){
        student.setID(studentsCounter);
        students.add(student);
        studentsCounter++;
    }

    public boolean updateStudent(int ID, Student newStudent){
        for (Student student : students){
            if (student.getID() == ID){
                student.setFirstName(newStudent.getFirstName());
                student.setLastName(newStudent.getLastName());
                student.setAge(newStudent.getAge());
                student.setPassword(newStudent.getPassword());
                student.setEmail(newStudent.getEmail());
                return true;
            }
        }
        return false;
    }

    public boolean deleteStudent(int ID){
        for (int i = 0; i < students.size(); i++){
            if (students.get(i).getID() == ID){
                students.remove(i);
                return true;
            }
        }
        return false;
    }

    public ArrayList<Student> getStudentsByAgeGroup(int min, int max){
        ArrayList<Student> studentsWithinAgeGroup = new ArrayList<>();
        for (Student student : students){
            if (student.getAge() >= min && student.getAge() <= max){
                studentsWithinAgeGroup.add(student);
            }
        }
        return studentsWithinAgeGroup;
    }

    public ArrayList<Student> getTopRankedStudents(){
        ArrayList<Student> topRankedStudents = new ArrayList<>();
        for (Student student : students){
            if (student.getAvrGPA() >= 4.5){
                topRankedStudents.add(student);
            }
        }
        return topRankedStudents;
    }
}
