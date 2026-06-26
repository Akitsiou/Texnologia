package com.example.statistics;

public class VarianceStatisticStrategy extends TemplateStatisticStrategy{

	@Override
	protected void doActualCalculation() {
		// TODO Auto-generated method stub
		value = descriptiveStatistics.getVariance();
	}

}
