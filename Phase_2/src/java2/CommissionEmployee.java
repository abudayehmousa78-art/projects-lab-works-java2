package java2;

import java.time.LocalDate;

public class CommissionEmployee extends Employee {

	private double totalSales;
	private double price;

	public CommissionEmployee(double totalSales, double price, String empNo, String departmentName,
			String First_Name, String Last_Name,LocalDate Date_of_Birth, String Mobile_Number,
	        String Personal_Email, String Work_Email, String Company_Name, Address[] address) {
		
		super(empNo, departmentName, First_Name, Last_Name, Date_of_Birth, Mobile_Number, Personal_Email, Work_Email, Company_Name, address);
		
		setTotalSales(totalSales);
		setPrice(price);
	}

	public double getTotalSales() {
		return totalSales;
	}

	public void setTotalSales(double totalSales) {
		if (totalSales >= 0) {
			this.totalSales = totalSales;
		} else {
			System.out.println("invalid input");
		}
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		if (price >= 0) {
			this.price = price;
		} else {
			System.out.println("invalid input");
		}
	}


	@Override
	public String toString() {
		return super.toString() + "CommissionEmployee [totalSales=" + totalSales + ", price=" + price + ", payment = " +pay()+ "]";
	}

	public double pay() {
		double sales = totalSales * price;
		double commission = 0;
		if (sales < LOW_SALES_LIMIT) {
			commission = sales * LOW_COMMISSION;
		} else if (sales >= LOW_SALES_LIMIT && sales <= HIGH_SALES_LIMIT) {
			commission = sales * MID_COMMISSION;
		} else if (sales > HIGH_SALES_LIMIT) {
			commission = sales * HIGH_COMMISSION;
		}
		return commission;
	}

}
