package p2;

public class P2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a = 1, b = 2, c = 3, d = 100;
		d = 0;

		if (a == b) {
			d++;
		}

		if (a == b) {
			d++;
		} else if (a == c) {
			d=d+1;
		}

		if (a + b >= c) {
			d++;
		}
		if (a + b + c >= 100) {
			d++;
		}

		System.out.println("d hat den Wert: " + d);
	}
}
