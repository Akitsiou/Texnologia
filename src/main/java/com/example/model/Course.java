package com.example.model;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(name="course")
public class Course {
	
	private ArrayList<StudentRegistration> studentRegistrations = new ArrayList<StudentRegistration>();
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="courseID")
	private int courseID;
	@Column(name="name")
	private String name;
	@Column(name="syllabus")
	private String syllabus;
	@Column(name="year")
	private int year;
	@Column(name="semester")
	private int semester;
	@Column(name="intructorLoginName")
	private String intructorLoginName;
	
	
	public Course(int courseID, String name, String syllabus, int year, int semester, String intructorLoginName) {
		super();
		this.courseID = courseID;
		this.name = name;
		this.syllabus = syllabus;
		this.year = year;
		this.semester = semester;
		this.intructorLoginName = intructorLoginName;
	}
	
	public Course() {
		// TODO Auto-generated constructor stub
	}

	public void setStudentRegistrations(ArrayList<StudentRegistration> studentRegistrations){
		this.studentRegistrations = studentRegistrations;
	}
	public int getCourseID() {
		return courseID;
	}
	public void setCourseID(int courseID) {
		this.courseID = courseID;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getSyllabus() {
		return syllabus;
	}
	public void setSyllabus(String syllabus) {
		this.syllabus = syllabus;
	}
	public int getYear() {
		return year;
	}
	public void setYear(int year) {
		this.year = year;
	}
	public int getSemester() {
		return semester;
	}
	public void setSemester(int semester) {
		this.semester = semester;
	}
	public String getIntructorLoginName() {
		return intructorLoginName;
	}
	public void setIntructorLoginName(String intructorLoginName) {
		this.intructorLoginName = intructorLoginName;
	}
	public ArrayList<StudentRegistration> getStudentRegistrations() {
		return studentRegistrations;
	}

	public void update(Course other) {
		// TODO Auto-generated method stub
		this.name = other.name;
		this.syllabus = other.syllabus;
		this.year = other.year;
		this.semester = other.semester;
		this.intructorLoginName = other.intructorLoginName;
	}

	public void updateStudentRegistration(StudentRegistration studentRegistration) {
		// TODO Auto-generated method stub
		int i = 0;
		for(i = 0; i < studentRegistrations.size(); i++) {
			StudentRegistration temp = studentRegistrations.get(i);
			if(temp.getStudentID() == studentRegistration.getStudentID()) {
				temp.update(studentRegistration);
				break;
			}
		}
		
	}

	public void saveStudentRegistration(StudentRegistration studentRegistration) {
		// TODO Auto-generated method stub		
		studentRegistrations.add(studentRegistration);
	}

	public ArrayList<Double> getOverallGrades() {
		// TODO Auto-generated method stub
		ArrayList<Double> overallGrades = new ArrayList<Double>();
		

		for(int i = 0; i < studentRegistrations.size(); i++) {
			StudentRegistration temp = studentRegistrations.get(i);
			overallGrades.add(temp.getOverallGrade());
		}
		return overallGrades;
	}


	public void gradeAll() {
		ArrayList<StudentRegistration> studentRegistrations = null;
		
		for(int i = 0; i < studentRegistrations.size(); i++) {
			StudentRegistration temp = studentRegistrations.get(i);
			temp.grade();
		}
	}
}
