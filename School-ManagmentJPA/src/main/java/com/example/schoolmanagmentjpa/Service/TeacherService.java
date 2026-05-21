package com.example.schoolmanagmentjpa.Service;

import com.example.schoolmanagmentjpa.API.ApiException;
import com.example.schoolmanagmentjpa.DTO.IN.TeacherDTO;
import com.example.schoolmanagmentjpa.DTO.OUT.AddressDTOOUT;
import com.example.schoolmanagmentjpa.DTO.OUT.CourseDTOOUT;
import com.example.schoolmanagmentjpa.DTO.OUT.TeacherDTOOUT;
import com.example.schoolmanagmentjpa.Model.Course;
import com.example.schoolmanagmentjpa.Model.Teacher;
import com.example.schoolmanagmentjpa.Repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TeacherService {

    private final TeacherRepository teacherRepository;

    // get
    public List<TeacherDTOOUT> getTeachers(){

        List<TeacherDTOOUT> list = new ArrayList<>();
        for(Teacher teacher : teacherRepository.findAll()){
            list.add(convertToDTO(teacher));
        }

        return list;
    }

    //add
    public void addTeacher(TeacherDTO teacherDTO){

        Teacher teacher = teacherRepository.findTeacherByEmail(teacherDTO.getEmail());
        if(teacher != null){
            throw new ApiException("teacher already exists");
        }

        Teacher t = new Teacher();

        t.setName(teacherDTO.getName());
        t.setAge(teacherDTO.getAge());
        t.setEmail(teacherDTO.getEmail());
        t.setSalary(teacherDTO.getSalary());

        teacherRepository.save(t);
    }

    //update
    public void updateTeacher(Integer id, TeacherDTO teacherDTO){
        Teacher teacher = teacherRepository.findTeacherById(id);

        if(teacher == null){
            throw new ApiException("teacher not found");
        }

        teacher.setName(teacherDTO.getName());
        teacher.setAge(teacherDTO.getAge());
        teacher.setEmail(teacherDTO.getEmail());
        teacher.setSalary(teacherDTO.getSalary());

        teacherRepository.save(teacher);
    }

    //delete
    public void deleteTeacher(Integer id){
        Teacher teacher = teacherRepository.findTeacherById(id);
        if(teacher == null){
            throw new ApiException("teacher not found");
        }
        teacherRepository.delete(teacher);
    }

    //get Teacher details
    public TeacherDTOOUT getTeacherDetails(Integer id){
        Teacher teacher = teacherRepository.findTeacherById(id);
        if(teacher == null){
            throw new ApiException("teacher not found");
        }
        return convertToDTO(teacher);
    }

    //DTO method
    public TeacherDTOOUT convertToDTO(Teacher teacher){
        List<CourseDTOOUT> courses = new ArrayList<>();
        if(teacher.getCourses() != null){
            for(Course course : teacher.getCourses()){
                courses.add(new CourseDTOOUT(course.getId(), course.getName()));
            }
        }

        AddressDTOOUT addressDTOOUT = null;
        if(teacher.getAddress() != null){
            addressDTOOUT = new AddressDTOOUT(teacher.getAddress().getId(), teacher.getAddress().getArea(), teacher.getAddress().getStreet(), teacher.getAddress().getBuildingNumber());
        }

        return new TeacherDTOOUT(teacher.getId(), teacher.getName(), teacher.getAge(), teacher.getEmail(), teacher.getSalary(), addressDTOOUT, courses);
    }
}