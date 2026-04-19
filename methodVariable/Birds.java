package methodVariable;

public class Birds {
//variable--> state of the project
	String color;
	String name;
	double weight;

	// behaviour of birds-->
	public void fly() {
		System.out.println("Birds can fly");
	}

	public static void main(String[] args) {
		// create first object of birds class
		Birds b1 = new Birds();
		b1.color = "green ";
		b1.name = "Parrot ";
		b1.weight = 4;
		System.out.println("*****print first object data");
		System.out.println("first object state---> " + b1.color + "" + b1.name + "" + b1.weight);
		b1.fly();

		// create second object
		Birds b2 = new Birds();
		b2.color = "black";
		b2.name = "crow";
		b2.weight = 2;
		System.out.println("*****print second object data");
		System.out.println("second object state---> " + b2.color + " " + b2.name + " " + b2.weight);
		b2.fly();
	}
}
