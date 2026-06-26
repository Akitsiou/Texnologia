package com.example.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.dao.CourseDAO;
import com.example.model.Course;
import com.example.model.EntityManager;
import com.example.model.StudentRegistration;
import com.example.service.CourseService;
import com.example.service.CourseServiceImpl;
import com.example.service.StudentRegistrationImpl;
import com.example.service.StudentRegistrationService;
import com.example.statistics.KurtosisStrategy;
import com.example.statistics.MaxStatisticStrategy;
import com.example.statistics.MeanStatisticStrategy;
import com.example.statistics.MedianStatisticStrategy;
import com.example.statistics.MinStatisticStrategy;
import com.example.statistics.PercentilesStatisticStrategy25;
import com.example.statistics.PercentilesStatisticStrategy75;
import com.example.statistics.SkewnessStatisticStrategy;
import com.example.statistics.StandarDeviationStatisticStrategy;
import com.example.statistics.StatisticStrategy;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@Controller
public class CoursesMgtAppController {
	@Autowired
	private EntityManager entityManager; 
	@Autowired
	private CourseService courseService;
	@Autowired
	private StudentRegistrationService registrationService;
	
	private int courseID;
	
	private String getLoginName() {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		String currentPrincipalName = authentication.getName();
		return currentPrincipalName;
	}
	@GetMapping("/login")
	public String login() {
		return "login";
	}
	
	@PostMapping("/saveCourse")
	public String saveCourse(@ModelAttribute("instructorCourse")Course course) {
		courseService.save(course);
		return "redirect:/";
	}
	
	@GetMapping("/openFormSaveCourse")
    public String openFormSave(Model model) {
		Course instructorCourse = new Course();
		model.addAttribute("instructorCourse", instructorCourse);
        return "saveCourseForm";
    }
    @GetMapping("/")
	public String findCourseByInstructorLogin(Model model){
    	model.addAttribute("instructorCourses", courseService.findCourseByInstructorLogin(getLoginName()));
		return "index";
	}
    
    
    @GetMapping("/openFormUpdateCourse/{id}")
    public String openFormUpdateCourse(Model model, @PathVariable(value = "id") long id) {
    	List<Course> instructorCourses = courseService.findCourseByInstructorLogin(getLoginName());
    	Course instructorCourse = null;
    	for(int i = 0; i < instructorCourses.size(); i++) {
			Course course = instructorCourses.get(i);
			if(course.getCourseID() == (int)id) {
				instructorCourse = course;
				break;
			}
		}
    	if(instructorCourse != null) {
			model.addAttribute("instructorCourse", instructorCourse);
	        return "updateCourseForm";
    	}
    	else {
    		return "redirect:/";
    	}
    }
   
    @GetMapping("/deleteCourse/{id}")
	public String delete(Model model, @PathVariable(value = "id") long id) {
		courseService.delete((int)id);
		model.addAttribute("instructorCourses", courseService.findCourseByInstructorLogin(getLoginName()));
		return "index";
	}
	
	@PostMapping("/updateCourse")
	public String updateCourse(@ModelAttribute("instructorCourse")Course instructorCourse) {
		courseService.update(instructorCourse);
		
		return "redirect:/";
	}
	@GetMapping("/backToList")
	public String backToStudentRegistrationList(Model model) {
		
		List<Course> instructorCourses = courseService.findCourseByInstructorLogin(getLoginName());
    	Course instructorCourse = null;
    	for(int i = 0; i < instructorCourses.size(); i++) {
			Course course = instructorCourses.get(i);
			if(course.getCourseID() == courseID) {
				instructorCourse = course;
				break;
			}
		}
    	if(instructorCourse != null) {
			model.addAttribute("instructorCourse", instructorCourse);
	        model.addAttribute("studentRegistrations", registrationService.findRegistrationsByCourseId(courseID));
			return "courseIndex";
    	}
    	else {
    		return "redirect:/";
    	}
	}
	@GetMapping("/editCourse/{id}")
	public String findRegistrationsByCourseId(Model model, @PathVariable(value = "id") long id) {
		// TODO Auto-generated method stub
		courseID = (int)id;
		List<Course> instructorCourses = courseService.findCourseByInstructorLogin(getLoginName());
    	Course instructorCourse = null;
    	for(int i = 0; i < instructorCourses.size(); i++) {
			Course course = instructorCourses.get(i);
			if(course.getCourseID() == id) {
				instructorCourse = course;
				break;
			}
		}
    	model.addAttribute("studentRegistrations",registrationService.findRegistrationsByCourseId(courseID));
		return "courseIndex";

	}
	
	@GetMapping("/deleteStudentRegistration/{id}")
	public String deleteStudentRegistration(Model model, @PathVariable(value = "id") long id) {
		// TODO Auto-generated method stub
		registrationService.delete((int)id);
		
		List<Course> instructorCourses = courseService.findCourseByInstructorLogin(getLoginName());
    	Course instructorCourse = null;
    	
    	for(int i = 0; i < instructorCourses.size(); i++) {
			Course course = instructorCourses.get(i);
			if(course.getCourseID() == courseID) {
				instructorCourse = course;
				break;
			}
		}
		model.addAttribute("studentRegistrations", registrationService.findRegistrationsByCourseId(courseID));
		
		return "courseIndex";
		
	}

	@GetMapping("/openFormSaveStudentRegistration")
    public String openFormSaveStudentRegistration(Model model) {
		StudentRegistration studentRegistration = new StudentRegistration();
		model.addAttribute("studentRegistration", studentRegistration);
        return "saveStudentRegistrationForm";
    }
	
	@PostMapping("/saveStudentRegistration")
	public String saveStudentRegistration(Model model, @ModelAttribute("studentRegistration")StudentRegistration studentRegistration) {
		// TODO Auto-generated method stub

		registrationService.save(studentRegistration);
		model.addAttribute("studentRegistrations",registrationService.findRegistrationsByCourseId(courseID));
		return "courseIndex";
	}
	
	@GetMapping("/openFormUpdateStudentRegistration/{id}")
    public String openFormUpdateStudentRegistration(Model model, @PathVariable(value = "id") long id) {
		List<StudentRegistration> studentRegistrations = registrationService.findRegistrationsByCourseId(courseID);
		StudentRegistration studentRegistration = null;
		for(int i = 0; i < studentRegistrations.size(); i++) {
			StudentRegistration student = studentRegistrations.get(i);
			if(student.getStudentID() == (int)id) {
				studentRegistration = student;
				break;
			}
		}
		if(studentRegistration != null) {
			System.out.println("ok");
			model.addAttribute("studentRegistration", studentRegistration);
	        return "updateStudentRegistrationForm";
		}
		else {
			model.addAttribute("studentRegistrations", registrationService.findRegistrationsByCourseId(courseID));
			//model.addAttribute("instructorCourse", instructorCourse);
			return "courseIndex";
		}
    }
	

	@GetMapping("/openFormEditStudentRegistration/{id}")
    public String openFormEditStudentRegistration(Model model, @PathVariable(value = "id") long id) {
		List<StudentRegistration> studentRegistrations = registrationService.findRegistrationsByCourseId(courseID);
		StudentRegistration studentRegistration = null;
		for(int i = 0; i < studentRegistrations.size(); i++) {
			StudentRegistration student = studentRegistrations.get(i);
			if(student.getStudentID() == (int)id) {
				studentRegistration = student;
				break;
			}
		}
		if(studentRegistration != null) {
			System.out.println("ok");
			model.addAttribute("studentRegistration", studentRegistration);
	        return "editStudentRegistrationForm";
		}
		else {
			model.addAttribute("studentRegistrations", registrationService.findRegistrationsByCourseId(courseID));
			return "courseIndex";
		}
    }
	
	@PostMapping("/updateStudentRegistration")
	public String updateStudentRegistration(Model model, @ModelAttribute("studentRegistration")StudentRegistration studentRegistration) {
		// TODO Auto-generated method stub
		
		List<Course> instructorCourses = courseService.findCourseByInstructorLogin(getLoginName());
    	Course instructorCourse = null;
    	int id = studentRegistration.getCourseID();
    	for(int i = 0; i < instructorCourses.size(); i++) {
			Course course = instructorCourses.get(i);
			if(course.getCourseID() == id) {
				instructorCourse = course;
				break;
			}
		}
		registrationService.update(studentRegistration);
		model.addAttribute("studentRegistrations", registrationService.findRegistrationsByCourseId(courseID));
		//model.addAttribute("instructorCourse", instructorCourse);
		return "courseIndex";
		
	}
	
	@GetMapping("/gradeStudents")
    public String gradeStudents(Model model) {
    	List<StudentRegistration> studentRegistrations = registrationService.findRegistrationsByCourseId(courseID);
		for(int i = 0; i < studentRegistrations.size(); i++) {
			StudentRegistration studentRegistration = studentRegistrations.get(i);
			studentRegistration.grade();
			System.out.println(studentRegistration.getOverallGrade());
			registrationService.update(studentRegistration);
		}
    
		model.addAttribute("studentRegistrations", registrationService.findRegistrationsByCourseId(courseID));
		return "courseIndex";
    }
	@GetMapping("/gradeStats")
    public String gradeStats(Model model) {
		List<Course> instructorCourses = courseService.findCourseByInstructorLogin(getLoginName());
    	Course instructorCourse = null;
    	for(int i = 0; i < instructorCourses.size(); i++) {
			Course course = instructorCourses.get(i);
			if(course.getCourseID() == courseID) {
				instructorCourse = course;
				break;
			}
		}
    	List<StudentRegistration> list = registrationService.findRegistrationsByCourseId(courseID);
    	ArrayList<StudentRegistration> arrayList = new ArrayList<StudentRegistration>();
    	arrayList.addAll(list);
    	instructorCourse.setStudentRegistrations(arrayList);
    	((CourseServiceImpl)courseService).setCourse(instructorCourse);
    	List<StudentRegistration> studentRegistrations = registrationService.findRegistrationsByCourseId(courseID);
		makeStatistics();
		model.addAttribute("statisticsMap", ((CourseServiceImpl)courseService).getCourseStatistics());
		return "statistics";
    }
	private void makeStatistics() {
		List<StatisticStrategy> statCalculationStrategies = new ArrayList<StatisticStrategy>(); 
		List<String> statCalculationStrategiesNames = new ArrayList<String>();
		
		StatisticStrategy strategy = new StandarDeviationStatisticStrategy();
		statCalculationStrategies.add(strategy);
		statCalculationStrategiesNames.add("Standar deviation");
		
		strategy = new KurtosisStrategy();
		statCalculationStrategies.add(strategy);
		statCalculationStrategiesNames.add("Kurtosis");
		
		strategy = new MaxStatisticStrategy();
		statCalculationStrategies.add(strategy);
		statCalculationStrategiesNames.add("Max");
		
		strategy = new MeanStatisticStrategy();
		statCalculationStrategies.add(strategy);
		statCalculationStrategiesNames.add("Mean");
		
		strategy = new MedianStatisticStrategy();
		statCalculationStrategies.add(strategy);
		statCalculationStrategiesNames.add("Median");
		
		strategy = new MinStatisticStrategy();
		statCalculationStrategies.add(strategy);
		statCalculationStrategiesNames.add("Min");

		strategy = new SkewnessStatisticStrategy();
		statCalculationStrategies.add(strategy);
		statCalculationStrategiesNames.add("Skewness");
		
		strategy = new PercentilesStatisticStrategy25();
		statCalculationStrategies.add(strategy);
		statCalculationStrategiesNames.add("Percentile 25");
		
		strategy = new PercentilesStatisticStrategy75();
		statCalculationStrategies.add(strategy);
		statCalculationStrategiesNames.add("Percentile 75");
		

		((CourseServiceImpl)courseService).setStatCalculationStrategies(statCalculationStrategies);
		((CourseServiceImpl)courseService).setStatCalculationStrategiesNames(statCalculationStrategiesNames);
		
	}
}
