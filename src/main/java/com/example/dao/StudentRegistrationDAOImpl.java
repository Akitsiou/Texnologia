package com.example.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;

import com.example.model.EntityManager;
import com.example.model.StudentRegistration;

@Configuration
public class StudentRegistrationDAOImpl implements StudentRegistrationDAO{
	@Autowired
	private EntityManager entityManager;
	
	@Autowired
	private StudentRegistrationJpa studentRegistrationJpa;
	
	public StudentRegistrationDAOImpl(EntityManager entityManager) {
		super();
	}

	@Override
	public List<StudentRegistration> findRegistrationsByCourseId(int courseID) {
		// TODO Auto-generated method stub
		List<StudentRegistration> registrations = studentRegistrationJpa.findAll();
		System.out.println("size " + registrations.size());
		return entityManager.findRegistrationsByCourseId(registrations, courseID);
	}

	@Override
	public void delete(int studentID) {
		// TODO Auto-generated method stub
		List<StudentRegistration> registrations = studentRegistrationJpa.findAll();
		StudentRegistration studentRegistration = entityManager.find(registrations, studentID);
		studentRegistrationJpa.delete(studentRegistration);
	}

	@Override
	public void save(StudentRegistration studentRegistration) {
		// TODO Auto-generated method stub
		entityManager.saveStudentRegistration(studentRegistration);
		studentRegistrationJpa.save(studentRegistration);
	}

	@Override
	public void update(StudentRegistration studentRegistration) {
		// TODO Auto-generated method stub

		StudentRegistration studentRegistration2 = studentRegistrationJpa.getOne(studentRegistration.getStudentID());
		studentRegistration2.update(studentRegistration);
		studentRegistrationJpa.save(studentRegistration2);
		entityManager.updateStudentRegistration(studentRegistration);
	}

}
