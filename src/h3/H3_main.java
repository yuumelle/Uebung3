package h3;

public class H3_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//Sind noch Fixplätze frei und noch Personen auf der Warteliste, so wird so vielen
//Personen ein Fixplatz zugewiesen, bis entweder keine Fixplätze mehr frei sind oder keine
//keine Personen mehr auf der Wartelilste stehen.
		
//Am Ende des Porgramms müssen die Werte von fix, wanted und istVoll den Gegebenheiten
//angepasst sein. Haben beispielsweise keine weiteren Personen einen Fixplatz erhalten
//so entspricht der Wert von fix weiterhin seinen Startwert.

int max=5;
int fix=2;
int wartend=2;
boolean istVoll = true;

if(max - fix > 0 && wartend > 1) { //wenn es freie Plätze gibt und Leute auf der WL stehen
	if (wartend <= (max-fix)) { // WL <= freie Plätze
		fix +=wartend;
		wartend = 0; // bis keine Person auf der WL steht
	} else { // mehr Leute in der WL als freie Plätze
		wartend -= (max-fix);
		fix = max; // alle von der WL werden einen Fixplatz bekommen bis Plätze voll sind
	}

	}

if (max <= fix) {
	istVoll = true;
} else {
	istVoll = false;
}
System.out.println("Fixplatz: " +fix);
System.out.println("Warteliste: " +wartend);
System.out.println("Ist voll: " + istVoll);
} }


