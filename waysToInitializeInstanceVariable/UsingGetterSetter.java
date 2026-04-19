package waysToInitializeInstanceVariable;

public class UsingGetterSetter {
	int empId;
	String name;

	// set method------->parameter
	public void setId(int empId) {
		this.empId = empId;
	}

	public void setName(String name) {
		this.name = name;
	}

	// get method------>return type
	public int getId() {
		return empId;
	}

	public String getName() {
		return name;
	}

	public static void main(String[] args) {
		UsingGetterSetter a1 = new UsingGetterSetter();
		a1.setId(101);
		a1.setName("amit");

		int empId = a1.getId();
		String name = a1.getName();

		System.out.println(empId + " " + name);
		// System.out.println(a1.getId() + " " + a1.getName());
	}
}
