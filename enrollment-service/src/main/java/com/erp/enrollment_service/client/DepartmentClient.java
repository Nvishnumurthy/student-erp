package com.erp.enrollment_service.client;


import com.erp.enrollment_service.dto.DepartmentDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "department-service")
public interface DepartmentClient {
    @GetMapping("/api/departments/{id}")
    DepartmentDto getDepartmentById(@PathVariable Long id);
}

