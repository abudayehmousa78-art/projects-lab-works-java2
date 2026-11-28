package java2;

import java.util.Comparator;

public class SortByFirstName implements Comparator<StaffMember>{

	@Override
	public int compare(StaffMember a, StaffMember b) {
		return a.getFirstName().compareTo(b.getFirstName());
	}

}


