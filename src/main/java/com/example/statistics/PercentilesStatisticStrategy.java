package com.example.statistics;

public class PercentilesStatisticStrategy extends TemplateStatisticStrategy{

	@Override
	protected void doActualCalculation() {
		// TODO Auto-generated method stub
		value = descriptiveStatistics.getMean();
	}

}
