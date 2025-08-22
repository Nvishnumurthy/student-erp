package com.erp.student_service.service;

import com.erp.student_service.dto.StudentDto;
import com.erp.student_service.model.Student;
import com.erp.student_service.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;


import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;

    public  StudentDto mapToDto(Student student){
        return StudentDto.builder()
                .studentId(student.getStudentId())
                .firstName(student.getFirstName())
                .lastName(student.getLastName())
                .age(student.getAge())
                .gender(student.getGender())
                .email(student.getEmail())
                .enrollmentDate(student.getEnrollmentDate())
                .build();

    }

    public StudentDto createStudent(StudentDto insert){
            Student student = Student.builder()
                    .studentId(insert.getStudentId())
                    .firstName(insert.getFirstName())
                    .lastName(insert.getLastName())
                    .age(insert.getAge())
                    .email(insert.getEmail())
                    .enrollmentDate(insert.getEnrollmentDate())
                    .build();
            Student saved =  studentRepository.save(student);
            return  mapToDto(saved);
    }

    public List<StudentDto> getAllStudents(){
        return studentRepository.findAll()
                .stream()
                .map(this :: mapToDto)
                .toList();
    }

    public StudentDto getStudentById(Integer id , String requester)  {
        Student student= studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("student not found"));
        if (!isRequesterAllowed(student, requester)) {
            throw new AccessDeniedException("You cannot access this student's data");
        }
        return mapToDto(student);
    }

    public void deleteById(Integer id){
          studentRepository.deleteById(id);
    }

    public StudentDto updateById(Integer id ,StudentDto dto , String requester){
        Student student= studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("student not found"));
        if (!isRequesterAllowed(student, requester)) {
            throw new AccessDeniedException("You cannot access this student's data");
        }
        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());
        student.setAge(dto.getAge());
        student.setEmail(dto.getEmail());
        student.setGender(dto.getGender());
        student.setEnrollmentDate(dto.getEnrollmentDate());
        return mapToDto(studentRepository.save(student));
    }

    private boolean isRequesterAllowed(Student student, String requester) {
        return student.getEmail().equalsIgnoreCase(requester) || requester.equalsIgnoreCase("admin");
    }

}
