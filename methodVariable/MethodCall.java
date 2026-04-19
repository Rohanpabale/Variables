package methodVariable;

public class MethodCall {

	// user define static method /class level method
	public static void write() {
		System.out.println("write method get called");
	}

	// instance method /object level method /non static method
	public void read() {
		System.out.println("read method get called");
	}

//main method 
	public static void main(String[] args) {
		System.out.println("main method get called");

		MethodCall.write(); // static method so we call using **class name

		MethodCall m1 = new MethodCall();// object created using new keyword **remember-->object name same as class name
		m1.read();// instance method so we call using **object name

	}
}
