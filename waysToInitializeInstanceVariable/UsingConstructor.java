package waysToInitializeInstanceVariable;

public class UsingConstructor {
	int empId;
	String name;

	public UsingConstructor(int empId, String name) {
		this.empId = empId;
		this.name = name;

	}

	public void display() {
		System.out.println("employee Id : " + empId + " -----> employee Name : " + name);
	}

	public static void main(String[] args) {
		UsingConstructor a1 = new UsingConstructor(101, "amit");
		a1.display();
		UsingConstructor a2 = new UsingConstructor(102, "sumit");
		a2.display();
		UsingConstructor a3 = new UsingConstructor(103, "ramesh");
		a3.display();
	}

}
