package java2;

import java.util.Comparator;

public class SortByMobile implements Comparator<StaffMember>{

	@Override
	public int compare(StaffMember a, StaffMember b) {
		return a.getMobileNumber().compareTo(b.getMobileNumber());
	}

}
