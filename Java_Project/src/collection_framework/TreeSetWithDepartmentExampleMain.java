package collection_framework;

import java.util.Comparator;
import java.util.SortedSet;
import java.util.TreeSet;

public class TreeSetWithDepartmentExampleMain {

	public static void main(String[] args) {
		Comparator<Department> headCountAscComp = 
				new DepartmentHeadCountAscendingComparator();
		Comparator<Department> headCountDescComp =
				new DepartmentHeadCountDescendingComparator();
		
		
		//SortedSet<Department> allDepartments = new TreeSet<>(); //Since no reference is passed, default algorithm gets used
		SortedSet<Department> allDepartments = new TreeSet<>(headCountAscComp);//Customized algorithm gets used
		Department d1 = new Department(1, "Accounts", 5);
		Department d2 = new Department(2, "Information Technology", 50);
		Department d3 = new Department(3, "Transport", 7);
		Department d4 = new Department(4, "Admin", 8);
		Department d5 = new Department(5, "Human Resource", 12);
		
		allDepartments.add(d1);
		allDepartments.add(d2);
		allDepartments.add(d3);
		allDepartments.add(d4);
		allDepartments.add(d5);
		
		for(Department currentDept : allDepartments)
			System.out.println(currentDept);
		

	}

}
