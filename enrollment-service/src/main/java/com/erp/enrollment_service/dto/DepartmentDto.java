package com.erp.enrollment_service.dto;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DepartmentDto {

    private Long departmentId;
    private String name;
    private String head;
    private String email;
    private Integer facultyCount;
}