package waysToInitializeInstanceVariable;

import java.util.Scanner;

//scanner class-----> using getter setter
public class StudentTest3 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
// first student info usinng setter method
		System.out.println("enter first student info");

		System.out.println("enter your id");
		int userId = sc.nextInt();

		System.out.println("enter your name");
		String userName = sc.next();

		Student s1 = new Student(); // first object of student class

		// set id and name using setter method
		s1.setId(userId);
		s1.setName(userName);

		// printing using get method
		System.out.println(s1.getId()); // printing values using getter method
		System.out.println(s1.getName());

		// second student info
		System.out.println("enter second student info");

		System.out.println("enter your id");
		int userId2 = sc.nextInt();

		System.out.println("enter your name");
		String userName2 = sc.next();

		// set id using setter method
		Student s2 = new Student();
		s2.setId(userId2);
		s2.setName(userName2);

		// print using getter method
		System.out.println(s2.getId()); // ***** getter method is used to print the value which we set using setter
										// method *****
		System.out.println(s2.getName());

	}
}
