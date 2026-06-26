package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.example.model.StudentRegistration;

class StudentRegistrationTest {
	private static StudentRegistration studentRegistration;
	
	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		studentRegistration = new StudentRegistration(0, "name", 2022, 8, 1);

	}

	@BeforeEach
	void setUp() throws Exception {
		studentRegistration = new StudentRegistration(0, "name", 2022, 8, 1);

	}

	@Test
	void testUpdate() {
		StudentRegistration studentRegistration1 = new StudentRegistration(0, "name3", 2002, 9, 10);
		
		studentRegistration.update(studentRegistration1);
		assertEquals(0, studentRegistration.getStudentID());
		assertEquals(1, studentRegistration.getCourseID());
		assertEquals(9, studentRegistration.getSemester());
		assertEquals("name3", studentRegistration.getName());
		assertEquals(2002, studentRegistration.getYear());
	}

}
