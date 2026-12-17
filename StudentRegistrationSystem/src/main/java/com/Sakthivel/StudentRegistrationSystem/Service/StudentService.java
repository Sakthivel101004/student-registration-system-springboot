package com.Sakthivel.StudentRegistrationSystem.Service;

import com.Sakthivel.StudentRegistrationSystem.DTO.StudentDTO;
import com.Sakthivel.StudentRegistrationSystem.Entity.StudentEntity;
import com.Sakthivel.StudentRegistrationSystem.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;

    public String studentdata(StudentDTO studentDTO){
        StudentEntity studentEntity = new StudentEntity(studentDTO.getId(),studentDTO.getName(),studentDTO.getAge(),studentDTO.getEmail(),studentDTO.getDepartment());
        studentRepository.save(studentEntity);
        return "Student inserted successfully";
    }

    public List<StudentDTO> displayAllStudents(){
       List<StudentEntity> sdata=studentRepository.findAll();
        List<StudentDTO> data=new ArrayList<>();

        for(StudentEntity all:sdata){
            StudentDTO studentDTO=new StudentDTO();
            studentDTO.setSerialno(all.getSerialno());
            studentDTO.setId(all.getId());
            studentDTO.setName(all.getName());
            studentDTO.setAge(all.getAge());
            studentDTO.setEmail(all.getEmail());
            studentDTO.setDepartment(all.getDepartment());
            data.add(studentDTO);
            data.add(studentDTO);
        }

return data;
    }


}
