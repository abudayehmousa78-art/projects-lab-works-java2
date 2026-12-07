package java2;

import java.time.LocalDate;
import java.util.*;

public class Drive {

	public static void main(String[] args) {

		ArrayList<StaffMember> list = new ArrayList<>();
		list.add(new HourlyEmployee((short) 100, 21, "40", "mousa Debartment", "Mousa", "Saed",
				LocalDate.of(2007, 9, 3), "059447142", "abudayehmousa78@gmail.com", "Birzeit@gmail.com", "Birzeit",
				new Address[] { new Address("AlAmeerHassan", "Birzeit", "Palistine") }));
		list.add(new HourlyEmployee((short) 100, 10, "15", "yacoub Debartment", "Yacoub", "Saed",
				LocalDate.of(2008, 9, 3), "059443442", "ayacoub@gmail.com", "Birzeit@gmail.com", "Birzeit",
				new Address[] { new Address("AlHashmia", "Ramallah", "Palistine") }));

		list.add(new WeeklyEmployee((byte) 2, (short) 500, "40", "mousa Debartment", "Mousa", "Saed",
				LocalDate.of(2007, 9, 3), "059447142", "abudayehmousa78@gmail.com", "Birzeit@gmail.com", "Birzeit",
				new Address[] { new Address("AlAmeerHassan", "Birzeit", "Palistine") }));
		list.add(new WeeklyEmployee((byte) 2, (short) 500, "40", "mousa Debartment", "Mousa", "Saed",
				LocalDate.of(2007, 9, 3), "059447142", "abudayehmousa78@gmail.com", "Birzeit@gmail.com", "Birzeit",
				new Address[] { new Address("AlAmeerHassan", "Birzeit", "Palistine") }));

		list.add(new SalariedEmployee(25000, "40", "mousa Debartment", "Mousa", "Saed", LocalDate.of(2007, 9, 3),
				"059447142", "abudayehmousa78@gmail.com", "Birzeit@gmail.com", "Birzeit",
				new Address[] { new Address("AlAmeerHassan", "Birzeit", "Palistine") }));
		list.add(new SalariedEmployee(25000, "40", "mousa Debartment", "Mousa", "Saed", LocalDate.of(2007, 9, 3),
				"059447142", "abudayehmousa78@gmail.com", "Birzeit@gmail.com", "Birzeit",
				new Address[] { new Address("AlAmeerHassan", "Birzeit", "Palistine") }));

		list.add(new CommissionEmployee(50, 4, "40", "mousa Debartment", "Mousa", "Saed", LocalDate.of(2007, 9, 3),
				"059447142", "abudayehmousa78@gmail.com", "Birzeit@gmail.com", "Birzeit",
				new Address[] { new Address("AlAmeerHassan", "Birzeit", "Palistine") }));
		list.add(new CommissionEmployee(50, 4, "40", "mousa Debartment", "Mousa", "Saed", LocalDate.of(2007, 9, 3),
				"059447142", "abudayehmousa78@gmail.com", "Birzeit@gmail.com", "Birzeit",
				new Address[] { new Address("AlAmeerHassan", "Birzeit", "Palistine") }));

		list.add(new ContractEmployee(900, (byte) 100, "40", "mousa Debartment", "Mousa", "Saed",
				LocalDate.of(2007, 9, 3), "059447142", "abudayehmousa78@gmail.com", "Birzeit@gmail.com", "Birzeit",
				new Address[] { new Address("AlAmeerHassan", "Birzeit", "Palistine") }));
		list.add(new ContractEmployee(900, (byte) 100, "40", "mousa Debartment", "Mousa", "Saed",
				LocalDate.of(2007, 9, 3), "059447142", "abudayehmousa78@gmail.com", "Birzeit@gmail.com", "Birzeit",
				new Address[] { new Address("AlAmeerHassan", "Birzeit", "Palistine") }));
		
		list.add(new EmployeeBasedCommission(20,50, 4, "40", "mousa Debartment", "Mousa", "Saed", LocalDate.of(2007, 9, 3),
				"059447142", "abudayehmousa78@gmail.com", "Birzeit@gmail.com", "Birzeit",
				new Address[] { new Address("AlAmeerHassan", "Birzeit", "Palistine") }));
		list.add(new EmployeeBasedCommission(20,50, 4, "40", "mousa Debartment", "Mousa", "Saed", LocalDate.of(2007, 9, 3),
				"059447142", "abudayehmousa78@gmail.com", "Birzeit@gmail.com", "Birzeit",
				new Address[] { new Address("AlAmeerHassan", "Birzeit", "Palistine") }));
		

		
		
		
		printList(list);
		System.out.println("total payment is : " + totalPayment(list));
		System.out.println("avarag payment is :" + averagePayment(list));
		ArrayList<StaffMember> above = aboveAverage(list);
		System.out.println("employe  above average : ");
		printList(above);
		StaffMember top = maxPayment(list);
		System.out.println("top payment : " + top);
		System.out.println("================================");
		System.out.println("Sorting ascending by payment : ");
		runSortTests(list);
		runShallowCloneTest(list);

	}

	public static void printList(ArrayList<StaffMember> list) {

		for (StaffMember l : list) {
			System.out.println("Staffmamber Info ::::" + l.toString());
			System.out.println("====================================");

		}
	}

	public static double totalPayment(ArrayList<StaffMember> list) {
		if (list.isEmpty())
			return 0;
		double sum = 0;
		for (StaffMember e : list) {
			sum += e.pay();
		}
		return sum;
	}

	public static double averagePayment(ArrayList<StaffMember> list) {
		if (list.isEmpty())
			return 0;
		return totalPayment(list) / list.size();
	}

	public static ArrayList<StaffMember> aboveAverage(ArrayList<StaffMember> list) {

		ArrayList<StaffMember> result = new ArrayList<>();
		double average = averagePayment(list);
		for (StaffMember e : list) {
			if (e.pay() > average) {
				result.add(e);
			}
		}
		return result;
	}

	public static StaffMember maxPayment(ArrayList<StaffMember> list) {

		if (list.isEmpty()) {
			return null;
		}
		StaffMember max = list.get(0);
		for (StaffMember e : list) {
			if (e.pay() > max.pay()) {
				max = e;
			}
		}
		return max;
	}

	public static ArrayList<StaffMember> deepClone(ArrayList<StaffMember> list) {
		ArrayList<StaffMember> result = new ArrayList<>();
		for (StaffMember s : list) {
			result.add(s.clone());
		}
		return result;
	}

	public static void runSortTests(ArrayList<StaffMember> list) {

		ArrayList<StaffMember> copy = deepClone(list);
		StaffMember firstOriginal = list.get(0);

		Collections.sort(copy);
		System.out.println("Sort by pay (compareTo)");
		printList(copy);

		Collections.sort(copy, new SortByFirstName());
		System.out.println("Sort by first name");
		printList(copy);

		Collections.sort(copy, new SortByMobile());
		System.out.println("Sort by mobile number");
		printList(copy);

		Collections.sort(copy, new SortByAge());
		System.out.println("Sort by age");
		printList(copy);

		System.out.println("\n===== deep clone test =====");
		System.out.println("copy == list ? " + (copy == list));
		System.out.println("same size ? " + (copy.size() == list.size()));
		System.out.println("original order unchanged ? " + (list.get(0) == firstOriginal));
		System.out.println("same objects inside ? " + (list.contains(copy.get(0))));

		StaffMember s = copy.get(0);
		String oldCompany = s.getCompanyName();
		s.setCompanyName("CHANGED");
		boolean affected = false;
		for (StaffMember x : list) {
			if (x.getCompanyName().equals("CHANGED")) {
				affected = true;
			}
		}
		System.out.println("changing object in copy affects original ? " + affected);
		s.setCompanyName(oldCompany);

		copy.remove(0);
		System.out.println("after copy.remove(0): copy=" + copy.size() + ", original=" + list.size());
	}
	
	public static void runShallowCloneTest(ArrayList<StaffMember> list) {

		ArrayList<StaffMember> shallow = (ArrayList<StaffMember>) list.clone();

		System.out.println("\n===== shallow clone test =====");
		System.out.println("shallow == list ? " + (shallow == list));
		System.out.println("same size ? " + (shallow.size() == list.size()));
		System.out.println("same objects inside ? " + (shallow.get(0) == list.get(0)));

		StaffMember s = shallow.get(0);
		String oldCompany = s.getCompanyName();
		s.setCompanyName("CHANGED");
		System.out.println("changing object in shallow affects original ? " + list.get(0).getCompanyName().equals("CHANGED"));
		s.setCompanyName(oldCompany);

		shallow.remove(0);
		System.out.println("after shallow.remove(0): shallow=" + shallow.size() + ", original=" + list.size());
	}
	

}
