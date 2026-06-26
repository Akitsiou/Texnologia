package com.example.statistics;

public class PercentilesStatisticStrategy75 extends TemplateStatisticStrategy{

	@Override
	protected void doActualCalculation() {
		// TODO Auto-generated method stub
		value = descriptiveStatistics.getPercentile(75);
	}

}
