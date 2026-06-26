package com.example.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;


import com.example.model.Course;
import com.example.model.EntityManager;

@Configuration
public class CourseDAOImpl  implements CourseDAO {
	@Autowired
	private EntityManager entityManager;
	@Autowired
	private CourseJpa courseJpa;
	
	@Autowired
	public CourseDAOImpl() {
		
	}
	@Override
	public List<Course> findCourseByInstructorLogin(String instructorLoginName) {
		// TODO Auto-generated method stub
		List<Course> courses = courseJpa.findAll();
		entityManager.setCourses(courses);
		return entityManager.findCourseByInstructorLogin(instructorLoginName);
	}

	@Override
	public void delete(int courseID) {
		// TODO Auto-generated method stub
		courseJpa.deleteById(courseID);
		entityManager.deleteCourse(courseID);
	}




	@Override
	public void update(Course course) {
		// TODO Auto-generated method stub
		
		Course course1 = courseJpa.getById(course.getCourseID());
		course1.update(course);
		courseJpa.save(course1);
		entityManager.updateCourse(course);
	}

	
	@Override
	public void save(Course course) {
		entityManager.saveCourse(course);
		// TODO Auto-generated method stub
		courseJpa.save(course);
	}

	
	


}
