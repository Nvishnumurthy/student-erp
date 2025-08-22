package com.erp.enrollment_service.service;

import com.erp.enrollment_service.client.CourseClient;
import com.erp.enrollment_service.client.DepartmentClient;
import com.erp.enrollment_service.client.StudentClient;
import com.erp.enrollment_service.dto.CourseDto;
import com.erp.enrollment_service.dto.DepartmentDto;
import com.erp.enrollment_service.dto.EnrollmentDto;
import com.erp.enrollment_service.dto.StudentDto;
import com.erp.enrollment_service.kafka.EnrollmentProducer;
import com.erp.enrollment_service.mapper.EnrollmentMapper;
import com.erp.enrollment_service.model.Enrollment;
import com.erp.enrollment_service.repository.EnrollmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class EnrollmentService {
    @Autowired
    private EnrollmentRepository enrollmentRepository;
    @Autowired
    private StudentClient studentClient;
    @Autowired
    private CourseClient courseClient;
    @Autowired
    private DepartmentClient departmentClient;

    public EnrollmentDto enrollStudent(EnrollmentDto dto){
        StudentDto student = studentClient.getStudentById(dto.getStudentId());
        if(student == null){
            throw new RuntimeException("student not found");
        }
        CourseDto course = courseClient.getCourseById(dto.getCourseId());
        if(course == null){
            throw new RuntimeException("course not found");
        }
        Enrollment enrollment = EnrollmentMapper.toEntity(dto);
        enrollment.setEnrollmentDate(LocalDate.now());
        EnrollmentDto saved = EnrollmentMapper.toDTO(enrollmentRepository.save(enrollment));

        EnrollmentProducer.sendEnrollmentNotification(
                "student " + student.getFirstName() + " enrolled in course " + course.getCourseName()
        );
        return saved;
    }
    public EnrollmentDto getEnrollmentDetails(Long enrollmentId) {
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId)
                .orElseThrow(() -> new RuntimeException("Not found"));

        StudentDto student = studentClient.getStudentById(enrollment.getStudentId());
        CourseDto course = courseClient.getCourseById(enrollment.getCourseId());
        DepartmentDto department = departmentClient.getDepartmentById(enrollment.getDepartmentId());

        return EnrollmentDto.builder()
                .enrollmentId(enrollment.getEnrollmentId())
                .student(student)
                .course(course)
                .department(department)
                .build();
    }
    public List<EnrollmentDto> getAllEnrollments() {
        return enrollmentRepository.findAll()
                .stream()
                .map(EnrollmentMapper::toDTO)
                .toList();
    }

    public List<Enrollment> getEnrollmentsByDepartment(Long departmentId) {
        return enrollmentRepository.findAll()
                .stream()
                .filter(e -> e.getDepartmentId().equals(departmentId))
                .toList();
    }
    public long countEnrollmentsByCourse(Long courseId) {
        return enrollmentRepository.findAll()
                .stream()
                .filter(e -> e.getCourseId().equals(courseId))
                .count();
    }
    public List<EnrollmentDto> getEnrollmentsByStudent(Long studentId) {
        return enrollmentRepository.findByStudentId(studentId)
                .stream()
                .map(EnrollmentMapper::toDTO)
                .toList();
    }

    public List<EnrollmentDto> getEnrollmentsByCourse(Long courseId) {
        return enrollmentRepository.findByCourseId(courseId)
                .stream()
                .map(EnrollmentMapper::toDTO)
                .toList();
    }

}