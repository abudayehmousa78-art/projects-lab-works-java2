package java2;

public interface Payable {
	
	int MONTHS_IN_YEAR = 12;
	int REGULAR_HOURS = 120;
	double OVERTIME_RATE = 1.5;
	double LOW_SALES_LIMIT = 15000;
	double HIGH_SALES_LIMIT = 20000;
	double LOW_COMMISSION = 0.015;
	double MID_COMMISSION = 0.03;
	double HIGH_COMMISSION = 0.05;
	
	double pay();

}
