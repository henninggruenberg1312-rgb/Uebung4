package h1;

public class H1_main {
	public static void main (String[] args) {
		// Deklaration der Variabeln
		int zone = 6;
		double price = 50;
		
	
		// Fallunterscheidung
		switch (zone) {
		case 1:price = 2; System.out.print(" zone: "+zone+"  price: " + price);
		break;
		case 2:  price =2.35;
		System.out.print(" zone: "+ zone+ " price: "+price);
		break;
		case 3: 
		case 4:  price =2.85;
		System.out.print(" zone: "+ zone+ " price: "+price);
		break;
		case 5:  price = 3.55;
		System.out.print(" zone: "+zone+" price: "+price);
		break;
		default: price = 4;
		System.out.print(" zone: " + zone+ " price: "+price);
		}
		
}
}