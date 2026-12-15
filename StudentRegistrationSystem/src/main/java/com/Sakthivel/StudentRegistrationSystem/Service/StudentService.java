package com.Sakthivel.StudentRegistrationSystem.Service;

import com.Sakthivel.StudentRegistrationSystem.DTO.StudentDTO;
import com.Sakthivel.StudentRegistrationSystem.Entity.StudentEntity;
import com.Sakthivel.StudentRegistrationSystem.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;

    public String studentdata(StudentDTO studentDTO){
        StudentEntity studentEntity = new StudentEntity(studentDTO.getId(),studentDTO.getName(),studentDTO.getAge(),studentDTO.getEmail(),studentDTO.getDepartment());
        studentRepository.save(studentEntity);
        return "Student inserted successfully";
    }


}
