package h3;

public class H3_main {
	public static void main (String [] args) {
		// Deklaration der Variabeln
  float celciusFloat = 50.12f;
  float fahrenheitFloat = 50.12f;
  
  double celciusDouble = 50.12;
  double fahrenheitDouble = 50.12;
  
		// Umwandlung der Einheiten
		fahrenheitFloat = celciusFloat * (9/5) + 32;
		
		fahrenheitDouble = celciusDouble * (9/5) +32;
	
		System.out.print("Floatvariable:  "+ "celciusFloat: "+ celciusFloat+ " fahrenheitFloat: " + fahrenheitFloat);
		System.out.print("   Doublevariabel: "+ "celciusDouble: "+celciusDouble+ " fahrenheitDouble: "+ fahrenheitDouble);
}
}