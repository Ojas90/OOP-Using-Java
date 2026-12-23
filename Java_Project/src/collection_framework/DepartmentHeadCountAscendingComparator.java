package collection_framework;

import java.util.Comparator;

public class DepartmentHeadCountAscendingComparator 
implements Comparator<Department>{

	@Override
	public int compare(Department firstDept, Department secondDept) {
		// TODO Auto-generated method stub
		Integer firstHeadCount = firstDept.getHeadCount();
		Integer secondHeadCount = secondDept.getHeadCount();
		int comparison = firstHeadCount.compareTo(secondHeadCount);
		return comparison;
	}

}
