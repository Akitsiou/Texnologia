package com.example.dao;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.model.Course;

@Configuration
@Repository
public interface CourseJpa extends JpaRepository<Course, Integer>{

}
