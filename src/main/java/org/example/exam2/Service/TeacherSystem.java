package org.example.exam2.Service;

import org.example.exam2.Model.Teacher;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class TeacherSystem {

    ArrayList<Teacher> teachers = new ArrayList<>();

    public ArrayList<Teacher> getAllTeacher(){
        return teachers;
    }

    public void addNewTeacher(Teacher teacher){
        teachers.add(teacher);
    }

    public boolean updateTeacher(String id , Teacher teacher){
        for (int i = 0 ; i < teachers.size() ; i++){
            if (teachers.get(i).getId().equals(id)){
                teachers.set(i , teacher);
                return true;
            }
        }
        return false;
    }

    public boolean deleteTeacher(String id){
        for (int i = 0 ; i < teachers.size() ; i++){
            if (teachers.get(i).getId().equals(id)){
                teachers.remove(i);
                return true;
            }
        }
        return false;
    }

    public ArrayList<Teacher> getTeacherById(String id){
        ArrayList<Teacher> sameId = new ArrayList<>();
       for (Teacher t : teachers){
           if (t.getId().equals(id)){
               sameId.add(t);
                return sameId;
           }
       }
       return null;
    }

    public ArrayList<Teacher> getTeacherGreaterThan(int salary){
        ArrayList<Teacher> teachers1 = new ArrayList<>();
        for (Teacher t : teachers){
            if (t.getSalary() >= salary){
                teachers1.add(t);
            }
        }
        return teachers1;
    }
}
