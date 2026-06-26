package com.example.dao;

import java.util.List;

import com.example.model.Course;


public interface CourseDAO{
	public List<Course> findCourseByInstructorLogin(String instructorLoginName);
	public void delete(int studentID);
	public void save(Course course);
	public void update(Course course);
}
