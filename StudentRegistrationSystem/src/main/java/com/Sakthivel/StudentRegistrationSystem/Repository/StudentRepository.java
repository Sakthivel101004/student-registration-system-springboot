package com.Sakthivel.StudentRegistrationSystem.Repository;

import com.Sakthivel.StudentRegistrationSystem.Entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<StudentEntity,Integer>{
}
