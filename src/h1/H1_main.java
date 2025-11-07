package h1;

public class H1_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double guthaben = -100;
		double monEingang = 200;
		int rating = -2;
		boolean warnhinweis = true;
		boolean negativ = true;


//Ist der Wert von guthaben echt kleiner als 0, so muss der Wert von negativ auf true gesetzt werden, sonst auf false.
		if (guthaben < 0) {
			negativ = true;
		} else {
			negativ = false;
		}

// Ist der Wert von guthaben echt größer als 0, so wird auf den Startwert von rating der Wert von 2 addiert.
		if (guthaben > 0) {
			rating += 3;
		}

// Ist der Wert von guthaben gleich 0, so wird auf den Startwert von rating derWert 2 addiert
		else if (guthaben == 0) {
			rating += 2;
		}


		// else {//Ist der Wert von guthaben echt kleiner als 0
		if (monEingang >= guthaben) { //, und der Wert von monEIngang im Betrag größer als oder gleich dem Betrag es Wertes von guthaben, so wird auf den Startwert von rating der Wert 1 addiert
		rating++;
		} else { // der Wert von monEingang im Betrag kleiner als der Wert von guthaben im Betrag und der WErt von rating ist negativ, dann wird warnhinweis auf true gesetzt, ansonsten auf false
		rating --;
		} 

		
		
		
		if (guthaben < 0 && monEingang < guthaben && rating < 0) {
			warnhinweis = true;
		} else {
			warnhinweis = false;
	}
	  System.out.println("Rating: " + rating);
      System.out.println("Warnhinweis: " + warnhinweis);
      System.out.println("Negativ: " +negativ);

		
	}}
	

