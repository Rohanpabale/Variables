package variables;

public class Test {
	public static void main(String[] args) {

		Employee.employeeCompanyName = "tcs"; // here company name value is tcs

		// creating first object
		Employee e1 = new Employee();
		e1.employeeId = 101;
		e1.employeeName = "rohan pabale";
		e1.employeeDepartment = "developer";
		e1.employeeSalary = 250000;

		// creating second object
		Employee e2 = new Employee();
		e2.employeeId = 102;
		e2.employeeName = "prajwal hole";
		e2.employeeDepartment = "sales";
		e2.employeeSalary = 300000;
		e2.employeeCompanyName = "infosys"; // here the company name tcs is updated with the infosys

		System.out.println(e1.employeeId + " " + e1.employeeName + " " + e1.employeeDepartment + " " + e1.employeeSalary
				+ " " + Employee.employeeCompanyName); /*
														 * we call here the tcs value but the last updated value of
														  company name is infosys so tcs replaced with iinfosys
														 */
		System.out.println(e2.employeeId + " " + e2.employeeName + " " + e2.employeeDepartment + " " + e2.employeeSalary
				+ " " + e2.employeeCompanyName);
	}
}
