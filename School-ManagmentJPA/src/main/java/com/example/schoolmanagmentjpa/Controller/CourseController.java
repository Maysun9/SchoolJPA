package com.example.schoolmanagmentjpa.Controller;


import com.example.schoolmanagmentjpa.API.ApiResponse;
import com.example.schoolmanagmentjpa.DTO.IN.CourseDTO;
import com.example.schoolmanagmentjpa.Service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/course")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;
    @PostMapping("/add/{teacherId}")
    public ResponseEntity<?> addCourse(@PathVariable Integer teacherId, @RequestBody @Valid CourseDTO dto){
        courseService.addCourse(teacherId,dto);
        return ResponseEntity.status(200).body(new ApiResponse("course added"));
    }

    @GetMapping("/get")
    public ResponseEntity<?> getCourses(){
        return ResponseEntity.status(200).body(courseService.getCourses());
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable Integer id, @RequestBody @Valid CourseDTO dto){
        courseService.updateCourse(id,dto);
        return ResponseEntity.status(200).body(new ApiResponse("course updated"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable Integer id){
        courseService.deleteCourse(id);
        return ResponseEntity.status(200).body(new ApiResponse("course deleted"));
    }

    @GetMapping("/teacher-name/{courseId}")
    public ResponseEntity<?> getTeacherName(@PathVariable Integer courseId){
        return ResponseEntity.status(200).body(courseService.getTeacherName(courseId));
    }
}