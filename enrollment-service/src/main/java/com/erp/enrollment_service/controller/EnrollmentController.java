package com.erp.enrollment_service.controller;


import com.erp.enrollment_service.dto.EnrollmentDto;
import com.erp.enrollment_service.mapper.EnrollmentMapper;
import com.erp.enrollment_service.model.Enrollment;
import com.erp.enrollment_service.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {

    @Autowired
    private EnrollmentService enrollmentService;

    @PostMapping("/enrollStudent")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<EnrollmentDto> enrollStudent(@RequestBody EnrollmentDto dto) {
        return ResponseEntity.ok(enrollmentService.enrollStudent(dto));
    }

    @GetMapping("/getAll")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<EnrollmentDto>> getAllEnrollments() {
        return ResponseEntity.ok(enrollmentService.getAllEnrollments());
    }

    @GetMapping("/student/{studentId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<EnrollmentDto>> getByStudent(@PathVariable Long studentId) {
        return ResponseEntity.ok(enrollmentService.getEnrollmentsByStudent(studentId));
    }

    @GetMapping("/course/{courseId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<EnrollmentDto>> getByCourse(@PathVariable Long courseId) {
        return ResponseEntity.ok(enrollmentService.getEnrollmentsByCourse(courseId));
    }

    @GetMapping("/getBy/{id}/details")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<EnrollmentDto> getDetails(@PathVariable Long id ) {
        return ResponseEntity.ok(enrollmentService.getEnrollmentDetails(id));
    }

    @GetMapping("/department/{deptId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<Enrollment>> getByDept(@PathVariable Long deptId) {
        return ResponseEntity.ok(enrollmentService.getEnrollmentsByDepartment(deptId));
    }

    @GetMapping("/course/{courseId}/count")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Long> countByCourse(@PathVariable Long courseId) {
        return ResponseEntity.ok(enrollmentService.countEnrollmentsByCourse(courseId));
    }
}
