package com.example.service;

import java.util.List;

import com.example.model.Course;

public interface CourseService {
	public List<Course> findCourseByInstructorLogin(String instructorLogin);
	public void delete(int courseID);
	public void save(Course course);
	public void update(Course course);
	
}
