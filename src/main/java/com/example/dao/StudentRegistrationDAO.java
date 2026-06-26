package com.example.dao;

import java.util.List;

import com.example.model.StudentRegistration;

public interface StudentRegistrationDAO {
	public List<StudentRegistration> findRegistrationsByCourseId(int courseID);
	public void delete(int courseID);
	public void save(StudentRegistration studentRegistration);
	public void update(StudentRegistration studentRegistration);
}
