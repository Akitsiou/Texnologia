package com.example.statistics;

import java.util.ArrayList;

import org.apache.commons.math3.stat.descriptive.DescriptiveStatistics;

import com.example.model.Course;

public abstract class TemplateStatisticStrategy implements StatisticStrategy{
	protected double value;
	protected DescriptiveStatistics descriptiveStatistics = new DescriptiveStatistics();
	private Course course;
	
	@Override
	public double calculateStatistic(Course course) {
		// TODO Auto-generated method stub
		this.course = course;
		prepareDataset();
		doActualCalculation();
		return value;
	}

	private void prepareDataset() {
		ArrayList<Double> overallGrades = course.getOverallGrades();
		for(int i = 0; i < overallGrades.size(); i++) {
			descriptiveStatistics.addValue(overallGrades.get(i));
		}
	}
	protected abstract void doActualCalculation();
}
