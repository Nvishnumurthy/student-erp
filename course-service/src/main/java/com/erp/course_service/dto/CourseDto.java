package com.erp.course_service.dto;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CourseDto {

    private Long courseId;

    @NotBlank(message = "Course name is required")
    private String courseName;

    private String description;

    @Min(value = 1, message = "Credits must be at least 1")
    private int credits;

    private LocalDate startDate;
    private LocalDate endDate;
}
