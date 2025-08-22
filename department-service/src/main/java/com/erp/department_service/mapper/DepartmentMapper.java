package com.erp.department_service.mapper;

import com.erp.department_service.dto.DepartmentDto;
import com.erp.department_service.model.Department;

public class DepartmentMapper {
    public static DepartmentDto mapToDto(Department department) {
        return DepartmentDto.builder()
                .departmentId(department.getDepartmentId())
                .name(department.getName())
                .head(department.getHead())
                .email(department.getEmail())
                .facultyCount(department.getFacultyCount())
                .build();
    }

    public static Department mapToEntity(DepartmentDto dto) {
        return Department.builder()
                .departmentId(dto.getDepartmentId())
                .name(dto.getName())
                .head(dto.getHead())
                .email(dto.getEmail())
                .facultyCount(dto.getFacultyCount())
                .build();
    }
}

