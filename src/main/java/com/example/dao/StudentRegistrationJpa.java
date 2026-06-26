package com.example.dao;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.model.StudentRegistration;

@Configuration
@Repository
public interface StudentRegistrationJpa extends JpaRepository<StudentRegistration, Integer>{

}
