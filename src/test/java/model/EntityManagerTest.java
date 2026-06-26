package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.example.model.Course;
import com.example.model.EntityManager;
import com.example.model.StudentRegistration;

class EntityManagerTest {
	private static EntityManager entityManager;
	private static Course course;
	private static StudentRegistration studentRegistration;
	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		entityManager = new EntityManager();
		course = new Course(1, "test", "this is a test syllabus", 2022, 8, "instructor") ;
		studentRegistration = new StudentRegistration(0, "name", 2022, 8, 1);

	}

	@BeforeEach
	void setUp() throws Exception {
		entityManager = new EntityManager();
		course = new Course(1, "test", "this is a test syllabus", 2022, 8, "instructor") ;
		entityManager.saveCourse(course);
	}

	@Test
	void testSaveCourse() {
		Course course1 = new Course(1, "test", "this is a test syllabus", 2022, 8, "instructor") ;
		
		assertEquals(1, entityManager.getCoursesNumber());
		entityManager.saveCourse(course1);
		assertEquals(1, entityManager.getCoursesNumber());

	}

	@Test
	void testFindCourseByInstructorLogin() {
		Course course1 = new Course(2, "test2", "this is a test syllabus2", 2022, 8, "instructor") ;
		entityManager.saveCourse(course1);
		course1 = new Course(3, "test3", "this is a test syllabus3", 2022, 8, "instructor2") ;
		entityManager.saveCourse(course1);

		assertEquals(2, entityManager.findCourseByInstructorLogin("instructor").size());
		assertEquals(0, entityManager.findCourseByInstructorLogin("instructor3").size());
	}

	@Test
	void testDeleteCourse() {
		Course course1 = new Course(2, "test2", "this is a test syllabus2", 2022, 8, "instructor") ;
		entityManager.saveCourse(course1);
		
		entityManager.deleteCourse(1);
		assertEquals(1, entityManager.getCoursesNumber());
		entityManager.deleteCourse(1);
		assertEquals(1, entityManager.getCoursesNumber());
		
	}

	@Test
	void testUpdateCourse() {
		Course course2 = new Course(1, "course", "this is a changed test syllabus", 2002, 7, "instructor");
		
		entityManager.updateCourse(course2);
		
		assertEquals(1, course.getCourseID());
		assertEquals(2002, course.getYear());
		assertEquals("course", course.getName());
		assertEquals("this is a changed test syllabus", course.getSyllabus());
		assertEquals(7, course.getSemester());
		assertEquals("instructor", course.getIntructorLoginName());
	}

	

	
	@Test
	void testUpdateStudentRegistration() {
		entityManager.saveStudentRegistration(studentRegistration);
		StudentRegistration studentRegistration1 = new StudentRegistration(0, "name3", 2002, 9, 1);
		entityManager.updateStudentRegistration(studentRegistration1);

		assertEquals(0, studentRegistration.getStudentID());
		assertEquals(1, studentRegistration.getCourseID());
		assertEquals(9, studentRegistration.getSemester());
		assertEquals("name3", studentRegistration.getName());
		assertEquals(2002, studentRegistration.getYear());
		
	}

	@Test
	void testSaveStudentRegistration() {
		entityManager.saveStudentRegistration(studentRegistration);
		
		assertEquals(1, course.getStudentRegistrations().size());
	}

}
