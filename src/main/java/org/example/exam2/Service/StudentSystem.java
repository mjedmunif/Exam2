package org.example.exam2.Service;

import org.example.exam2.Model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class StudentSystem {

    ArrayList<Student> students = new ArrayList<>();


    public ArrayList<Student> getAllStudent(){
        return students;
    }

    public void addNewStudent(Student student){
        students.add(student);
    }

    public boolean updateStudent(String id , Student student){
        for (int i = 0 ; i < students.size() ; i++){
            if (students.get(i).getId().equals(id)){
                students.set(i , student);
                return true;
            }
        }
        return false;
    }


    public boolean deleteStudent(String id){
        for (int i = 0 ; i < students.size() ; i++){
            if (students.get(i).getId().equals(id)){
                students.remove(i);
                return true;
            }
        }
        return false;
    }

    public ArrayList<Student> getStudentByName(String name){
        ArrayList<Student> sameName = new ArrayList<>();
       for (Student s : students){
           if (s.getName().equalsIgnoreCase(name)){
               sameName.add(s);
                return sameName;
           }
       }
       return null;
    }

    public ArrayList<Student> getStudentsSameMajor(String major){
        ArrayList<Student> haveSameMajor = new ArrayList<>();
        for (Student s : students){
            if (s.getMajor().equalsIgnoreCase(major)){
                haveSameMajor.add(s);
            }
        }
        return haveSameMajor;
    }
}
