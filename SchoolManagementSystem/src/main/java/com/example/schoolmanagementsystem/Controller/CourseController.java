package com.example.schoolmanagementsystem.Controller;

import com.example.schoolmanagementsystem.Api.ApiResponse;
import com.example.schoolmanagementsystem.Model.Course;
import com.example.schoolmanagementsystem.Service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/course")
public class CourseController {

    private final CourseService courseService;

    @GetMapping("/get")
    public ResponseEntity<?>getCourses(){
        return ResponseEntity.ok(courseService.getAllCourses());
    }

    @PostMapping("/add")
    public ResponseEntity<?>addCourse(@RequestBody @Valid Course course){
        courseService.addCourse(course);
        return ResponseEntity.ok(new ApiResponse("course added successfully"));
    }

    @PutMapping("/assign/{teacherid}/{courseid}")
    public ResponseEntity<?>assign(@PathVariable Integer teacherid, @PathVariable Integer courseid){
        courseService.assignCourse(teacherid,courseid);
        return ResponseEntity.ok(new ApiResponse("course assigned successfully"));
    }

    @PutMapping("/assign/{courseid}")
    public ResponseEntity<?>updateCourse(@PathVariable Integer courseid, @RequestBody @Valid Course course){
        courseService.updateCourse(courseid,course);
        return ResponseEntity.ok(new ApiResponse("course updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?>deleteCourse(@PathVariable Integer id){
        courseService.deleteCourse(id);
        return ResponseEntity.ok(new ApiResponse("course delete successfully"));
    }

    @PutMapping("/unassign/{courseid}")
    public ResponseEntity<?>unAssign(@PathVariable Integer courseid){
        courseService.unassign(courseid);
        return ResponseEntity.ok(new ApiResponse("course is no longer has a teacher"));
    }

    @GetMapping("teacher-name/{courseid}")
    public ResponseEntity<?>teacherName(@PathVariable Integer courseid){
        return ResponseEntity.ok(courseService.teacherName(courseid));
    }

}
