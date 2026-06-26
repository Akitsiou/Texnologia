package com.example.statistics;

public class SkewnessStatisticStrategy extends TemplateStatisticStrategy {

	@Override
	protected void doActualCalculation() {
		// TODO Auto-generated method stub
		value = descriptiveStatistics.getSkewness();
	}

}
