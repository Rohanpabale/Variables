package variables;

public class StudentInfo {
	// declaration
	int id; // global variable ---->instance
	String name; // global variable ---->instance
	String city; // global variable ---->instance

//global variable ---->static
	static String instituteName; // static variable which is accesible from everywhere inside and outside of the
									// class

	public static void main(String[] args) {
		instituteName = "fusion";// directly acess casue it is a static variable

		// creating first object and acessing the instance variable using creating the
		// object
		StudentInfo s1 = new StudentInfo();
		s1.id = 101;
		s1.name = "rohan pabale";
		s1.city = "wagholi";

		// creating second object
		StudentInfo s2 = new StudentInfo();
		s2.id = 102;
		s2.name = "prajwal hole";
		s2.city = "shrigonda";

		// instituteName = s2.instituteName ********** both are correct to call static
		// variable
		System.out.println(s1.id + " " + s1.name + " " + s1.city + " " + instituteName);
		System.out.println(s2.id + " " + s2.name + " " + s2.city + " " + s2.instituteName);
	}
}
