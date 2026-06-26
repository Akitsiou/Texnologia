package com.example.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Service;

import com.example.dao.CourseDAO;
import com.example.dao.CourseDAOImpl;
import com.example.model.Course;
import com.example.model.EntityManager;
import com.example.statistics.StatisticStrategy;
@Configuration
@Service
public class CourseServiceImpl implements CourseService {
	private List<StatisticStrategy> statCalculationStrategies = new ArrayList<StatisticStrategy>(); 
	@Autowired
	private CourseDAO courseDAO;
	
	private Course course;
	private List<String> statCalculationStrategiesNames;
	
	public CourseServiceImpl(EntityManager entityManager) {
		

	}
	
	public CourseServiceImpl() {
		

	}
	public void setStatCalculationStrategiesNames(List<String> statCalculationStrategiesNames) {
		this.statCalculationStrategiesNames = statCalculationStrategiesNames;
	}


	public Map<String, Double> getCourseStatistics(){
		Map<String, Double> statisticsMap = new HashMap<String, Double>();
		for(int i = 0; i < statCalculationStrategies.size(); i++) {
			StatisticStrategy statisticStrategy = statCalculationStrategies.get(i);
			String key = statCalculationStrategiesNames.get(i);
			double value = statisticStrategy.calculateStatistic(course);
			statisticsMap.put(key, value);
		}
		return statisticsMap;
	}
	
	public void setCourse(Course course) {
		this.course = course;
	}
	
	public List<StatisticStrategy> getStatCalculationStrategies() {
		return statCalculationStrategies;
	}

	public void setStatCalculationStrategies(List<StatisticStrategy> statCalculationStrategies) {
		this.statCalculationStrategies = statCalculationStrategies;
	}

	@Override
	public List<Course> findCourseByInstructorLogin(String instructorLogin) {
		// TODO Auto-generated method stub
		return courseDAO.findCourseByInstructorLogin(instructorLogin);
	}

	@Override
	public void delete(int courseID) {
		// TODO Auto-generated method stub
		courseDAO.delete(courseID);
	}

	@Override
	public void save(Course course) {
		// TODO Auto-generated method stub
		courseDAO.save(course);
	}

	@Override
	public void update(Course course) {
		// TODO Auto-generated method stub
		courseDAO.update(course);
	}

}
