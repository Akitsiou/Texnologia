package com.example.service;

import java.util.List;

import com.example.model.StudentRegistration;

public interface StudentRegistrationService {
	public List<StudentRegistration> findRegistrationsByCourseId(int courseID);
	public void delete(int studentID);
	public void save(StudentRegistration studentRegistration);
	public void update(StudentRegistration studentRegistration);
	
}
