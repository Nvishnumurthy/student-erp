package com.erp.enrollment_service.mapper;

import com.erp.enrollment_service.dto.EnrollmentDto;
import com.erp.enrollment_service.model.Enrollment;

public class EnrollmentMapper {

    public static EnrollmentDto toDTO(Enrollment enrollment) {
        return EnrollmentDto.builder()
                .enrollmentId(enrollment.getEnrollmentId())
                .studentId(enrollment.getStudentId())
                .courseId(enrollment.getCourseId())
                .enrollmentDate(enrollment.getEnrollmentDate())
                .build();
    }

    public static Enrollment toEntity(EnrollmentDto dto) {
        return Enrollment.builder()
                .enrollmentId(dto.getEnrollmentId())
                .studentId(dto.getStudentId())
                .courseId(dto.getCourseId())
                .enrollmentDate(dto.getEnrollmentDate())
                .build();
    }
}

