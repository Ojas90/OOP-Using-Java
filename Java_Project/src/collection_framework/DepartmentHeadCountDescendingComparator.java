package collection_framework;

import java.util.Comparator;

public class DepartmentHeadCountDescendingComparator 
implements Comparator<Department>{

	@Override
	public int compare(Department firstDept, Department secondDept) {
		// TODO Auto-generated method stub
		Integer firstHeadCount = firstDept.getHeadCount();
		Integer secondHeadCount = secondDept.getHeadCount();
		int comparison = secondHeadCount.compareTo(firstHeadCount);
		return comparison;
	}

}
