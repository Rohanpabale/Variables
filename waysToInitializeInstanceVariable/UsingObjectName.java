package waysToInitializeInstanceVariable;

//using object name
public class UsingObjectName {
	int empId;
	String name;

	public static void main(String[] args) {
		UsingObjectName a1 = new UsingObjectName();
		a1.empId = 101;
		a1.name = "amit";
		System.out.println(a1.empId + " " + a1.name);

		UsingObjectName a2 = new UsingObjectName();
		a2.empId = 102;
		a2.name = "sumit";
		System.out.println(a2.empId + " " + a2.name);

		UsingObjectName a3 = new UsingObjectName();
		a3.empId = 103;
		a3.name = "ramesh";
		System.out.println(a3.empId + " " + a3.name);
	}
}
