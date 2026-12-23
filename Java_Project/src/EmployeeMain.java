
public class EmployeeMain {

	public static void main(String[] args) {
		Employee[] allEmployees = new Employee[3];
		allEmployees[0] = 
		new PermanentEmployee(101, "Ravi Dixit", 75000, 12500, 8500);
		allEmployees[1] =
		new ContractualEmployee(102, "Swati Joshi", 60000, 15500);
		allEmployees[2] =
		new PermanentEmployee(103, "Meena Naik", 70000, 9500, 7600);
		
		for(Employee currentEmployee : allEmployees) {
			String empName = currentEmployee.getName();
			float processedSalary = currentEmployee.processSalary();
			System.out.println("Name: " + empName);
			System.out.println("Gross Salary: " + processedSalary);
			System.out.println("-------------------------");
		}		
	}
}








