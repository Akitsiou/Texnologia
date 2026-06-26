package com.example.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;

import com.example.dao.StudentRegistrationDAO;
import com.example.dao.StudentRegistrationDAOImpl;
import com.example.model.EntityManager;
import com.example.model.StudentRegistration;
@Configuration
public class StudentRegistrationImpl implements StudentRegistrationService {
	@Autowired
	private StudentRegistrationDAO studentRegistrationDAO;
	
	public StudentRegistrationImpl(EntityManager entityManager) {
		// TODO Auto-generated constructor stub
		
	}
	public StudentRegistrationImpl() {
		// TODO Auto-generated constructor stub
	}
	@Override
	public List<StudentRegistration> findRegistrationsByCourseId(int courseID) {
		// TODO Auto-generated method stub
		return studentRegistrationDAO.findRegistrationsByCourseId(courseID);
	}

	@Override
	public void delete(int studentID) {
		// TODO Auto-generated method stub
		studentRegistrationDAO.delete(studentID);
	}

	@Override
	public void save(StudentRegistration studentRegistration) {
		// TODO Auto-generated method stub
		studentRegistrationDAO.save(studentRegistration);
	}

	@Override
	public void update(StudentRegistration studentRegistration) {
		// TODO Auto-generated method stub
		studentRegistrationDAO.update(studentRegistration);
	}

}
