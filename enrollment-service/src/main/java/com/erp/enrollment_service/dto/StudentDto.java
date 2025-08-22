package com.erp.enrollment_service.dto;


import lombok.*;
import java.time.LocalDate;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentDto {
    private Long studentId;
    private String firstName;
    private String lastName;
    private int age;
    private String gender;
    private String email;
    private LocalDate enrollmentDate;
}
