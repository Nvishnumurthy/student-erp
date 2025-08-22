package com.erp.department_service.controller;

import com.erp.department_service.dto.DepartmentDto;
import com.erp.department_service.service.DepartmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    private  DepartmentService service;
    public DepartmentController (DepartmentService service){
        this.service = service;
    }

    @PostMapping("/create")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<DepartmentDto> createNewDepartment(@RequestBody DepartmentDto dto) {
        return ResponseEntity.ok(service.createNew(dto));
    }

    @GetMapping("/getById/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<DepartmentDto> getDepartmentById(@PathVariable Long id , @RequestHeader("X-Username") String requester) {
        return ResponseEntity.ok(service.getById(id , requester));
    }

    @GetMapping("/grtAll")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<DepartmentDto>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @PutMapping("/update/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<DepartmentDto> updateDepartmentById(@PathVariable Long id,@RequestHeader("X-Username") String requester, @RequestBody DepartmentDto dto) {
        return ResponseEntity.ok(service.updateById(id, dto,requester));
    }

    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteDepartmentById(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

