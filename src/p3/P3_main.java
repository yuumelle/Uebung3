package p3;

public class P3_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int x = 5;
		int y = 6;
		int z = 7;

//Miniprogramm 1:

		if (x < 0) {
			x *= -1;
		}
		x = Math.abs(x); // kürzer, kompakte Funktion java
// x = x > 0 ? x: -x;
		System.out.println("Betrag von x: " + x);

		
//Miniprogramm 2:
		System.out.println("Quadrat von y: " + (y * y));

		
//Miniprogramm 3:
		if (z % 2 == 0) {
			System.out.println("z ist gerade!");
		} else {
			System.out.println("z ist ungerade!");
		}

	}

}
