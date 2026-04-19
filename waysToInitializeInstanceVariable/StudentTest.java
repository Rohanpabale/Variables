package waysToInitializeInstanceVariable;

import java.util.Scanner;

//ScannerClass---->using object reference 
public class StudentTest {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// ------------fisrt student info
		Student s1 = new Student(); // first object of student class

		System.out.println("*********enter first student data******");
		System.out.println("enter your id ");
		int userId = sc.nextInt();
		s1.id = userId;

		System.out.println("enter your name ");
		String userName = sc.next();
		s1.name = userName;

		// ----------second student info
		Student s2 = new Student(); // creating second object of student class

		System.out.println("*********enter second student data******");
		System.out.println("enter your id ");
		int userId2 = sc.nextInt();
		s2.id = userId2;

		System.out.println("enter your name ");
		String userName2 = sc.next();
		s2.name = userName2;

		System.out.println(s1.id);
		System.out.println(s1.name);

		System.out.println(s2.id);
		System.out.println(s2.name);

		// using toString method we can directly print the reference varible
		System.out.println(s1);
		System.out.println(s2);
	}
}
