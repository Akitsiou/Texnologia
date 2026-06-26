package com.example.statistics;

import com.example.model.Course;

public interface StatisticStrategy {
	public double calculateStatistic(Course course);
}
