package com.example.statistics;

public class MinStatisticStrategy extends TemplateStatisticStrategy{

	@Override
	protected void doActualCalculation() {
		// TODO Auto-generated method stub
		value = descriptiveStatistics.getMin();
	}

}
