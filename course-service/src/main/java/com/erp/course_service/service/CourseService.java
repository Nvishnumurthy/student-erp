package com.erp.course_service.service;


import com.erp.course_service.dto.CourseDto;
import com.erp.course_service.mapper.CourseMapper;
import com.erp.course_service.model.Course;
import com.erp.course_service.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    public CourseDto createCourse(CourseDto courseDto){
        Course course = CourseMapper.mapToEntity(courseDto);
        return CourseMapper.mapToDto(courseRepository.save(course));
    }
    public CourseDto getById(Long id , String requester){
         Course course = courseRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("course not found"));
        if (!isRequesterAllowed(course, requester)) {
            throw new AccessDeniedException("You cannot access this student's data");
        }
         return CourseMapper.mapToDto(course);

    }
    public List<CourseDto> getAll(){
        return courseRepository.findAll()
                .stream()
                .map(CourseMapper::mapToDto)
                .toList();
    }
    public CourseDto updateById(long id,CourseDto courseDto,String requester){
        Course course = courseRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("course not found"));
        if (!isRequesterAllowed(course, requester)) {
            throw new AccessDeniedException("You cannot access this student's data");
        }
        course.setCourseName(courseDto.getCourseName());
        course.setCredits(courseDto.getCredits());
        course.setDescription(courseDto.getDescription());
        course.setStartDate(courseDto.getStartDate());
        course.setEndDate(courseDto.getEndDate());
        return CourseMapper.mapToDto(courseRepository.save(course));
    }

    public void deleteById(Long id) {
        courseRepository.deleteById(id);
    }
    private boolean isRequesterAllowed(Course course, String requester) {
        return course.getCourseName().equalsIgnoreCase(requester) || requester.equals("admin");
    }
}
