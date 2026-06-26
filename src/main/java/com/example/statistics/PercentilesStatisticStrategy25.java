package com.example.statistics;

public class PercentilesStatisticStrategy25 extends TemplateStatisticStrategy{

	@Override
	protected void doActualCalculation() {
		// TODO Auto-generated method stub
		value = descriptiveStatistics.getPercentile(25);
	}

}
