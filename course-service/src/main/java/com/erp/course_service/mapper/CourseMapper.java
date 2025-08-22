package com.erp.course_service.mapper;

import com.erp.course_service.dto.CourseDto;
import com.erp.course_service.model.Course;

public class CourseMapper {
    public static CourseDto mapToDto(Course course){
        return CourseDto.builder()
                .courseId(course.getCourseId())
                .courseName(course.getCourseName())
                .credits(course.getCredits())
                .description(course.getDescription())
                .startDate(course.getStartDate())
                .endDate(course.getEndDate())
                .build();
    }
    public static Course mapToEntity(CourseDto courseDto){
        return Course.builder()
                .courseId(courseDto.getCourseId())
                .courseName(courseDto.getCourseName())
                .credits(courseDto.getCredits())
                .description(courseDto.getDescription())
                .startDate(courseDto.getStartDate())
                .endDate(courseDto.getEndDate())
                .build();
    }
}
