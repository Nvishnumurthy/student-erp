package com.erp.department_service.service;

import com.erp.department_service.dto.DepartmentDto;
import com.erp.department_service.model.Department;
import com.erp.department_service.repository.DepartmentRepository;
import com.erp.department_service.mapper.DepartmentMapper;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    public DepartmentDto createNew(DepartmentDto dto) {
        Department department = departmentRepository.save(DepartmentMapper.mapToEntity(dto));
        return DepartmentMapper.mapToDto(department);
    }

    public DepartmentDto getById(Long id , String requester) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(" Department Not found"));
        if (!isRequesterAllowed(department, requester)) {
            throw new AccessDeniedException("You cannot access this student's data");
        }
        return DepartmentMapper.mapToDto(department);
    }

    public List<DepartmentDto> getAll() {
        return departmentRepository.findAll()
                .stream()
                .map(DepartmentMapper::mapToDto)
                .toList();
    }

    public DepartmentDto updateById(Long id, DepartmentDto dto , String requester) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(" Department Not found"));

        if (!isRequesterAllowed(department, requester)) {
            throw new AccessDeniedException("You cannot access this student's data");
        }

        department.setName(dto.getName());
        department.setHead(dto.getHead());
        department.setEmail(dto.getEmail());
        department.setFacultyCount(dto.getFacultyCount());

        return DepartmentMapper.mapToDto(departmentRepository.save(department));
    }

    public void deleteById(Long id) {
        departmentRepository.deleteById(id);
    }

    private boolean isRequesterAllowed(Department department, String requester) {
        return department.getEmail().equalsIgnoreCase(requester) || requester.equals("admin");
    }

}

