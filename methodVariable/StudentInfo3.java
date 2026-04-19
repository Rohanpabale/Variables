package methodVariable;

public class StudentInfo3 {
	// variable-----state
	String name;
	int rollNo;
	double weight;
	char div;
	long mobileNo;

	// behaviour of students
	void info() {
		System.out.println("Information of the first student");
	}

	void info1() {
		System.out.println("Information of the second student");
	}

	public static void main(String[] args) {
		// create first object of StudentInfo3 class
		StudentInfo3 s1 = new StudentInfo3();
		s1.info();// calling method info()

		s1.name = "rohan pabale";
		s1.rollNo = 57;
		s1.weight = 50.5;
		s1.div = 'A';
		s1.mobileNo = 7420800183l;

		// printing the info
		System.out.println("name:- " + s1.name);
		System.out.println("roll no:- " + s1.rollNo);
		System.out.println("weight:- " + s1.weight);
		System.out.println("division:-" + s1.div);
		System.out.println("mobile no:- " + s1.mobileNo);

		// craete second object of studentinfo3 class
		StudentInfo3 s2 = new StudentInfo3();
		System.out.println(" ");
		
		s2.info1();// calling method info1()

		s2.name = "prajwal hole";
		s2.rollNo = 55;
		s2.weight = 56;
		s2.div = 'A';
		s2.mobileNo = 9172465678l;

		// printing second student info
		System.out.println("name:- " + s2.name);
		System.out.println("roll no:- " + s2.rollNo);
		System.out.println("weight:-" + s2.weight);
		System.out.println("division:- " + s2.div);
		System.out.println("mobile no:- " + s2.mobileNo);
	}

}
