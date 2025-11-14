package h2;

public class H2_main {
	public static void main (String [] args) {
		// Deklaration der Variabeln
		boolean x = true;
		boolean y = true;
		boolean a = true;
		boolean b = false;
		boolean c = true;
		int input = 1;
		
		// Fallunterscheidung
		switch (input) {
		case 0: x = false;
				y = false;
				a = false;
				b = false;
				c = true;
				System.out.print("x="+ x + " y=" + y + " a="+ a + " b="+b+ " c="+ c);
				break;
		case 1: x = false;
				y = true;
				a = false;
				b = true;
				c = false;
				System.out.print("x="+ x + " y=" + y + " a="+ a + " b="+b+ " c="+ c);
				break;
		case 10: x = true;
				 y = false;
				 a = false;
				 b = true;
				 c = true;
				 System.out.print("x="+ x + " y=" + y + " a="+ a + " b="+b+ " c="+ c);
				 break;
		case 11: x = true;
				 y = true;
				 a = true;
				 b = true;
				 c = false;
				 System.out.print("x="+ x + " y=" + y + " a="+ a + " b="+b+ " c="+ c);
		break;
		default: System.out.print("Error enter 0,1,10,11");
		break;
		
		
		}
		
		
		
	}

}
