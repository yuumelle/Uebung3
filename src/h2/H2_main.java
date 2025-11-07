package h2;

public class H2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int jahr = 2305;
		boolean schalt = true;
		
		
		if (jahr%400==0) {
			schalt = true;
		} else if (jahr%100==0) { 
			schalt = false;
		} else if (jahr%4==0) {
			schalt = true;
		} else {
			schalt = false;
		}
System.out.println("Jahr: " + jahr);
System.out.println("Es ist ein Schaltjahr: " +schalt);
	}

}
