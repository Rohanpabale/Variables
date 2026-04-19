package waysToInitializeInstanceVariable;

import java.util.Scanner;

//using scanner-------->Constructor
public class StudentTest2 {
	public static void main(String[] args) {

		// Scanner class object
		Scanner sc = new Scanner(System.in);

		// fisrt student info
		System.out.println("enter first student info");

		System.out.println("enter your id");
		int userId = sc.nextInt();

		System.out.println("enter your name");
		String userName = sc.next();

		// creating fisrt object
		Student s1 = new Student(userId, userName); // constructor get called
		System.out.println(s1.id);
		System.out.println(s1.name);

		// second student info
		System.out.println("enter second student info");

		System.out.println("enter your id");
		int userId2 = sc.nextInt();

		System.out.println("enter your name");
		String userName2 = sc.next();

		// creating second object
		Student s2 = new Student(userId2, userName2); // constructor get called again
		System.out.println(s2.id);
		System.out.println(s2.name);
	}
}
