package variables;

public class LocalGlobal {
	int x = 10;// global variable ------->instance/non-static

	public void m1() {
		int x = 9; // local variable---->define inside method
	}

	LocalGlobal() {
		int y = 30;// local variable define inside the constructor
	}

	{
		int pincode = 412207;// local variable define inside the block
	}

	public static void main(String[] args) {

	}
}
