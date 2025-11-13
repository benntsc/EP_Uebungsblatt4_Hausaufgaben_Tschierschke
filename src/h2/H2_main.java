package h2;

public class H2_main {

	public static void main(String[] args) {
		boolean x;
		boolean y;
		boolean a;
		boolean b;
		boolean c;

		int input = 0;

		input = 10;

		if (input == 10 || input == 11) {
			x = true;
		} else {
			x = false;
		}
		if (input == 1 || input == 11) {
			y = true;
		} else {
			y = false;
		}
		if (x == true && y == true) {
			a = true;
		} else {
			a = false;
		}
		if ((x == true) || !(x == y)) {
			b = true;
		} else {
			b = false;
		}
		if (x == true) {
			if (y == true) {
				c = false;
			} else {
				c = true;
			}
		} else {
			if (y == true) {
				c = false;
			} else {
				c = true;
			}
		}
		System.out.println("a = " + a + " b = " + b + " c = " + c);
		System.out.println("x = " + x + " y = " + y);
	}
}
