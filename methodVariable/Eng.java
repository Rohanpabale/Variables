package methodVariable;

public class Eng {
	public static void main(String[] args) {

		int math = 70;
		int physics = 55;
		int chem = 60;

		int total = math + physics + chem;// total marks

		System.out.println("total marks is " + total);// total marks printimg statement

		// if else used to check eligible or not
		if (total >= 150)
			System.out.println("eligible for engineering");
		else
			System.out.println("not eligible");

	}

}
