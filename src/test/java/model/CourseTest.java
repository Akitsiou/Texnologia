package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.example.model.Course;
import com.example.model.StudentRegistration;

class CourseTest {
	private static Course course;
	private static StudentRegistration studentRegistration;
	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		course = new Course(1, "test", "this is a test syllabus", 2022, 8, "instructor") ;
		studentRegistration = new StudentRegistration(0, "name", 2022, 8, 1);

	}
	
	@BeforeEach
	void setUpBeforeEach() throws Exception {
		course = new Course(1, "test", "this is a test syllabus", 2022, 8, "instructor") ;
	}
	@Test
	void testUpdate() {
		Course course2 = new Course(10, "course", "this is a changed test syllabus", 2002, 7, "instructor");
		
		course.update(course2);
		assertEquals(1, course.getCourseID());
		assertEquals(2002, course.getYear());
		assertEquals("course", course.getName());
		assertEquals("this is a changed test syllabus", course.getSyllabus());
		assertEquals(7, course.getSemester());
		assertEquals("instructor", course.getIntructorLoginName());
	}

	@Test
	void testUpdateStudentRegistration() {
		StudentRegistration studentRegistration1 = new StudentRegistration(0, "name3", 2002, 9, 10);
		course.saveStudentRegistration(studentRegistration);
		course.updateStudentRegistration(studentRegistration1);
		assertEquals(0, studentRegistration.getStudentID());
		assertEquals(1, studentRegistration.getCourseID());
		assertEquals(9, studentRegistration.getSemester());
		assertEquals("name3", studentRegistration.getName());
		assertEquals(2002, studentRegistration.getYear());
		
		
	}

	@Test
	void testSaveStudentRegistration() {
		course.saveStudentRegistration(studentRegistration);
		
		assertEquals(1, course.getStudentRegistrations().size());
	}

	@Test
	void testGetOverallGrades() {
		StudentRegistration studentRegistration = new StudentRegistration(0, "name", 2022, 8, 1);
		course.saveStudentRegistration(studentRegistration);
		
		assertEquals(1, course.getOverallGrades().size());
		
	}

}
