package service;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import com.example.dao.CourseDAO;
import com.example.model.Course;
import com.example.service.CourseService;
import com.example.service.CourseServiceImpl;

@ExtendWith(SpringExtension.class) // extends junit with spring test capabilities
class TestCourseService {
	@MockBean
	CourseDAO courseDAO;
	@MockBean
	CourseService courseService;
	
	
	
	@Test
	void testGetCourseStatistics() {
		fail("Not yet implemented");
	}

	@Test
	void testFindCourseByInstructorLogin() {
		ArrayList<Course> list = new ArrayList<Course>();
		Mockito.when(courseDAO.findCourseByInstructorLogin("user")).thenReturn(list);

		List<Course> l = courseService.findCourseByInstructorLogin("user");
		assertEquals(list.size(), 0);
	}

	@Test
	void testDelete() {
		fail("Not yet implemented");
	}

	@Test
	void testSave() {
		fail("Not yet implemented");
	}

	@Test
	void testUpdate() {
		fail("Not yet implemented");
	}

}
