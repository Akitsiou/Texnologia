package com.example.model;


import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="student_registration")
public class StudentRegistration {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="studentID")
	private int studentID;
	@Column(name="name")
	private String name;
	@Column(name="year")
	private int year;
	@Column(name="semester")
	private int semester;
	@Column(name="finalExam")
	private double finalExam;
	@Column(name="project")
	private double project;
	@Column(name="overallGrade")
	private double overallGrade;
	@Column(name="courseID")
	private int courseID;
	
	
	public StudentRegistration(int studentID, String name, int year, int semester, int courseID) {
		super();
		this.studentID = studentID;
		this.name = name;
		this.year = year;
		this.semester = semester;
		this.courseID = courseID;
	}

	public StudentRegistration() {
		// TODO Auto-generated constructor stub
	}

	public int getStudentID() {
		return studentID;
	}

	public void setStudentID(int studentID) {
		this.studentID = studentID;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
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

	public double getFinalExam() {
		return finalExam;
	}

	public void setFinalExam(double finalExam) {
		this.finalExam = finalExam;
	}

	public double getProject() {
		return project;
	}

	public void setProject(double project) {
		this.project = project;
	}

	public double getOverallGrade() {
		return overallGrade;
	}

	public void setOverallGrade(double overallGrade) {
		this.overallGrade = overallGrade;
	}

	public int getCourseID() {
		return courseID;
	}

	public void setCourseID(int courseID) {
		this.courseID = courseID;
	}

	public void update(StudentRegistration other) {
		// TODO Auto-generated method stub
		this.name = other.name;
		this.year = other.year;
		this.semester = other.semester;
		this.finalExam = other.finalExam;
		this.project = other.project;
	}
	
	public void grade() {
		this.overallGrade = 0.3*this.project + 0.7*this.finalExam;
	}
	
}
