package com.example.model;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
public class EntityManager {
	private List<Course> courses = new ArrayList<Course>();
	@Autowired
	public EntityManager() {
		
	}
	public void saveCourse(Course course) {
		for(int i = 0; i < courses.size(); i++) {
			Course temp = courses.get(i);
			if(temp.getCourseID() == course.getCourseID()){
				return;
			}
		}
		courses.add(course);
	}

	public List<Course> findCourseByInstructorLogin(String instructorLoginName) {
		// TODO Auto-generated method stub
		ArrayList<Course> instructorCourses = new ArrayList<Course>();
		for(int i = 0; i < courses.size(); i++) {
			Course temp = courses.get(i);
			if(temp.getIntructorLoginName().equals(instructorLoginName)){
				instructorCourses.add(temp);
			}
		}
		return instructorCourses;
	}

	public void deleteCourse(int courseID) {
		// TODO Auto-generated method stub
		int i = 0;
		for(i = 0; i < courses.size(); i++) {
			Course temp = courses.get(i);
			if(temp.getCourseID() == courseID){
				break;
			}
		}
		if(i < courses.size())
			courses.remove(i);
	}

	public void updateCourse(Course course) {
		// TODO Auto-generated method stub
		System.out.println("update " + course.getCourseID());
		for(int i = 0; i < courses.size(); i++) {
			Course temp = courses.get(i);
			if(temp.getCourseID() == course.getCourseID()){
				temp.update(course);
			}
		}
	}

	public List<StudentRegistration> findRegistrationsByCourseId(List<StudentRegistration> registrations, int courseID) {
		// TODO Auto-generated method stub
		List<StudentRegistration> registrationsCourse = new ArrayList<StudentRegistration>();
		for(int i = 0; i < registrations.size(); i++) {
			StudentRegistration temp = registrations.get(i);
			if(temp.getCourseID() == courseID){
				registrationsCourse.add(temp);
			}
		}
		return registrationsCourse;
	}


	public void updateStudentRegistration(StudentRegistration studentRegistration) {
		// TODO Auto-generated method stub
		int courseID = studentRegistration.getCourseID();
		for(int i = 0; i < courses.size(); i++) {
			Course temp = courses.get(i);
			if(temp.getCourseID() == courseID){
				temp.updateStudentRegistration(studentRegistration);
			}
		}
	}

	public void saveStudentRegistration(StudentRegistration studentRegistration) {
		// TODO Auto-generated method stub
		int courseID = studentRegistration.getCourseID();
		for(int i = 0; i < courses.size(); i++) {
			Course temp = courses.get(i);
			if(temp.getCourseID() == courseID){
				temp.saveStudentRegistration(studentRegistration);
			}
		}
	}
	
	public int getCoursesNumber() {
		return courses.size();
	}
	public void setCourses(List<Course> courses) {
		// TODO Auto-generated method stub
		this.courses = courses;
	}
	public StudentRegistration find(List<StudentRegistration> registrations, int studentID) {
		// TODO Auto-generated method stub
		for(int i = 0; i < registrations.size(); i++) {
			StudentRegistration studentRegistration = registrations.get(i);
			if(studentRegistration.getStudentID() == studentID){
				return studentRegistration;
			}
		}
		return null;
	}
}
