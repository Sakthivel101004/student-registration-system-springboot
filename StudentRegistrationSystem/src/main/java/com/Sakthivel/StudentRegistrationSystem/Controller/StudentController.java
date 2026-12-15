package com.Sakthivel.StudentRegistrationSystem.Controller;

import com.Sakthivel.StudentRegistrationSystem.DTO.StudentDTO;
import com.Sakthivel.StudentRegistrationSystem.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService studentService;
@PostMapping("/studentdata")
    public String studata(@RequestBody StudentDTO studentDTO){
        return studentService.studentdata(studentDTO);

}

}
