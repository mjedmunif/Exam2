package org.example.exam2.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.exam2.Api.ApiResponse;
import org.example.exam2.Model.Student;
import org.example.exam2.Service.StudentSystem;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/student")
@RequiredArgsConstructor
public class StudentController {

    private final StudentSystem studentSystem;

    @GetMapping("/get")
    public ArrayList<Student> getAllStudent(){
        return studentSystem.getAllStudent();
    }

    @RequestMapping("/add")
    public ResponseEntity<?> addNewStudents(@RequestBody @Valid Student student , Errors errors){
    if (errors.hasErrors()){
        String message = errors.getFieldError().getDefaultMessage();
        return ResponseEntity.status(400).body(message);
    }
    studentSystem.addNewStudent(student);
    return ResponseEntity.status(200).body(new ApiResponse("added new student successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable String id , @RequestBody @Valid Student student , Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean isUpdated = studentSystem.updateStudent(id , student);
        if (isUpdated){
            return ResponseEntity.status(200).body(new ApiResponse("updated student successfully"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable String id){
        boolean deleted = studentSystem.deleteStudent(id);
        if (deleted){
            return ResponseEntity.status(200).body(new ApiResponse("deleted student successfully"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("not found"));
    }

    @GetMapping("/byName/{name}")
    public ResponseEntity<?> getStudentBuName(@PathVariable String name){
        return ResponseEntity.status(200).body(studentSystem.getStudentByName(name));
    }

    @GetMapping("/byMajor/{major}")
    public ResponseEntity<?> getStudentsSameMajor(@PathVariable String major){
        return ResponseEntity.status(200).body(studentSystem.getStudentsSameMajor(major));
    }
}
