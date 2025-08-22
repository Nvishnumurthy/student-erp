package com.erp.course_service.controller;


import com.erp.course_service.dto.CourseDto;
import com.erp.course_service.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @PostMapping("/createNew")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<CourseDto> createNewCourse(@RequestBody CourseDto courseDto){
        CourseDto created = courseService.createCourse(courseDto);
        return ResponseEntity.ok(created);
    }
    @GetMapping("/getById/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public  ResponseEntity<CourseDto> getCourseById(@PathVariable("id") Long id, @RequestHeader("X-Username") String requester){
        CourseDto byId = courseService.getById(id,requester);
        return (byId!=null)? ResponseEntity.ok(byId):ResponseEntity.notFound().build();
    }
    @GetMapping("/getAll")
    @PreAuthorize("hasRole('ADMIN')")
    public  ResponseEntity<List<CourseDto>> getAllCourses(){
        List<CourseDto> details = courseService.getAll();
        return ResponseEntity.ok(details);
    }
    @PutMapping("/update/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public  ResponseEntity<CourseDto> updateCourseById(@PathVariable("id") Long id,@RequestHeader("X-Username") String requester,@RequestBody CourseDto courseDto){
        CourseDto updated = courseService.updateById(id,courseDto,requester);
        return (updated != null)?ResponseEntity.ok(updated):ResponseEntity.notFound().build();
    }
    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public  ResponseEntity<Void> deleteCourseById(@PathVariable("id") Long id){
        courseService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
