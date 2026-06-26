package com.example.statistics;

public class KurtosisStrategy extends TemplateStatisticStrategy{

	@Override
	protected void doActualCalculation() {
		// TODO Auto-generated method stub
		value = descriptiveStatistics.getKurtosis();
	}

}
