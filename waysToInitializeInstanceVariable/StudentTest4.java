package waysToInitializeInstanceVariable;

import java.util.Scanner;

public class StudentTest4 {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		// ---------------------------------
		System.out.println("enter first student info");
		System.out.println("enter your id");
		int userId = sc.nextInt();

		System.out.println("enter your name");
		String userName = sc.next();

		Student s1 = new Student(userId, userName); // creating first object and constructor get called
		System.out.println(s1.getId()); // printing value using getter
		System.out.println(s1.getName());
//-----------------------------------------------
		System.out.println("enter second student info");
		System.out.println("enter your id");
		int userId2 = sc.nextInt();

		System.out.println("enter your name");
		String userName2 = sc.next();

		Student s2 = new Student(userId2, userName2); // creating second object and constructor get called
		System.out.println(s2.getId());
		System.out.println(s2.getName()); // ---------->easier way
		
		//--------another way to print getter method 
		// int a = s2.getId();
		// System.out.println(a);
		// String b = s2.getName();
		// System.out.println(b);
	}
}
