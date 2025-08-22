package com.erp.student_service.controller;


import com.erp.student_service.dto.StudentDto;
import com.erp.student_service.model.Student;
import com.erp.student_service.service.StudentService;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class    StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping("/createNew")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<StudentDto> createNewStudent(@Valid @RequestBody StudentDto studentDto){
        StudentDto created = studentService.createStudent(studentDto);
        return ResponseEntity.ok(created);
    }
    @GetMapping("/getAll")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<StudentDto>> getAllStudentsDetails() {
        List<StudentDto> details = studentService.getAllStudents();
        return ResponseEntity.ok(details);
    }
    @GetMapping("/getById/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<StudentDto>  getStudentById(@PathVariable("id") Integer id , @RequestHeader("X-Username") String requester){
        StudentDto details = studentService.getStudentById(id , requester);
        return (details != null) ? ResponseEntity.ok(details) : ResponseEntity.notFound().build();
    }
    @DeleteMapping("/deleteById/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteStudentById(@PathVariable("id") Integer id){
         studentService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/update/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<StudentDto> updateStudentById(@PathVariable("id") Integer id ,@RequestHeader("X-Username") String requester,@RequestBody StudentDto dto){
        StudentDto updatedData = studentService.updateById(id,dto,requester);
        return (updatedData != null) ? ResponseEntity.ok(updatedData) : ResponseEntity.notFound().build();
    }

}
