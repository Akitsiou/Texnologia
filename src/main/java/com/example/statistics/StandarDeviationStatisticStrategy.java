package com.example.statistics;

public class StandarDeviationStatisticStrategy extends TemplateStatisticStrategy{

	@Override
	protected void doActualCalculation() {
		// TODO Auto-generated method stub
		value = descriptiveStatistics.getStandardDeviation();
	}

}
