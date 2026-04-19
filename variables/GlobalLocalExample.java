package variables;

public class GlobalLocalExample {
	int id = 101; // global ----->instance variable

	public void m1() {
		int id = 102;// local variable
		System.out.println(id);// 102
		System.out.println(this.id);// 101 ---->using this keyword we call the global variable

	}

	public static void main(String[] args) {
		GlobalLocalExample g1 = new GlobalLocalExample();
		g1.m1(); // method called using object
	}
}
