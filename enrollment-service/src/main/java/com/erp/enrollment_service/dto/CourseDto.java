package com.erp.enrollment_service.dto;

import lombok.*;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CourseDto {
    private Long courseId;
    private String courseName;
    private String description;
    private int credits;
    private LocalDate startDate;
    private LocalDate endDate;
}
