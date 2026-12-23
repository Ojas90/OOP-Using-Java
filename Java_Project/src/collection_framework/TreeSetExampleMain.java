package collection_framework;

import java.util.SortedSet;
import java.util.TreeSet;

public class TreeSetExampleMain {

	public static void main(String[] args) {
		SortedSet<String> deptNames = new TreeSet<>();
		deptNames.add("Education");
		deptNames.add("Admin");
		deptNames.add("Accounts");
		deptNames.add("Research");
		deptNames.add("Placement");
		
		for(String deptName : deptNames)
			System.out.println(deptName);
		System.out.println("---------------------------------");
		SortedSet<Integer> deptNos = new TreeSet<>();
		deptNos.add(4);
		deptNos.add(1);
		deptNos.add(2);
		deptNos.add(5);
		deptNos.add(3);
		for(Integer deptNo : deptNos)
			System.out.println(deptNo);
		
		

	}

}
