package com.example.schoolmanagmentjpa.Service;

import com.example.schoolmanagmentjpa.API.ApiException;
import com.example.schoolmanagmentjpa.DTO.IN.CourseDTO;
import com.example.schoolmanagmentjpa.DTO.OUT.CourseDTOOUT;
import com.example.schoolmanagmentjpa.Model.Course;
import com.example.schoolmanagmentjpa.Model.Teacher;
import com.example.schoolmanagmentjpa.Repository.CourseRepository;
import com.example.schoolmanagmentjpa.Repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final TeacherRepository teacherRepository;

    // get
    public List<CourseDTOOUT> getCourses() {
        List<CourseDTOOUT> list = new ArrayList<>();
        for (Course course : courseRepository.findAll()) {
            list.add(convertToDTO(course));
        }
        return list;
    }

    // add
    public void addCourse(Integer teacherId, CourseDTO dto) {
        Teacher teacher = teacherRepository.findTeacherById(teacherId);

        if (teacher == null) {
            throw new ApiException("teacher not found");
        }

        Course course = new Course();
        course.setName(dto.getName());
        course.setTeacher(teacher);

        courseRepository.save(course);
    }


    //update
    public void updateCourse(Integer id, CourseDTO dto) {
        Course course = courseRepository.findCourseById(id);
        if (course == null) {
            throw new ApiException("course not found");
        }
        course.setName(dto.getName());

        courseRepository.save(course);
    }

    //delete
    public void deleteCourse(Integer id) {
        Course course = courseRepository.findCourseById(id);
        if (course == null) {
            throw new ApiException("course not found");
        }
        courseRepository.delete(course);
    }

    //get teacher by name
    public String getTeacherName(Integer courseId) {
        Course course = courseRepository.findCourseById(courseId);
        if (course == null) {
            throw new ApiException("course not found");
        }
        return course.getTeacher().getName();
    }

    //DTO Method
    public CourseDTOOUT convertToDTO(Course course) {
        return new CourseDTOOUT(course.getId(), course.getName());
    }
}