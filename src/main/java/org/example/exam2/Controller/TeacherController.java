package org.example.exam2.Controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.exam2.Api.ApiResponse;
import org.example.exam2.Model.Teacher;
import org.example.exam2.Service.TeacherSystem;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/teacher")
@RequiredArgsConstructor
public class TeacherController {

    private final TeacherSystem teacherSystem;

    @GetMapping("/get")
    public ResponseEntity<?> getAllTeacher(){
        return ResponseEntity.status(200).body(teacherSystem.getAllTeacher());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addNewTeacher(@RequestBody @Valid Teacher teacher , Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        teacherSystem.addNewTeacher(teacher);
        return ResponseEntity.status(200).body(new ApiResponse("added teacher successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateTeacher(@PathVariable String id , @RequestBody @Valid Teacher teacher , Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean updated = teacherSystem.updateTeacher(id , teacher);
        if (updated){
            return ResponseEntity.status(200).body(new ApiResponse("updated teacher successfully"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("not found"));
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteTeacher(@PathVariable String id){
        boolean deleted = teacherSystem.deleteTeacher(id);
        if (deleted){
            return ResponseEntity.status(200).body(new ApiResponse("deleted Teacher successfully"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("not found"));
    }

    @GetMapping("/getById/{id}")
    public ResponseEntity<?> getTeacherById(@PathVariable String id){
        return ResponseEntity.status(200).body(teacherSystem.getTeacherById(id));
    }


    @GetMapping("/getBySalary/{salary}")
    public ResponseEntity<?> getTeacherBySalary(@PathVariable int salary){
        return ResponseEntity.status(200).body(teacherSystem.getTeacherGreaterThan(salary));
    }
}
