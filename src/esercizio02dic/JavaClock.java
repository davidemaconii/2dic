package esercizio02dic;

public class JavaClock {

	int currentTime;
	
	
	public void displayPartOfDay() {
	System.out.println("Che ore sono?");
		 if (currentTime < 0 || currentTime > 2359 || currentTime % 100 > 59) {
	         System.out.println("Orario non valido");
	     }
	     else if (currentTime >= 600 && currentTime <= 1159) {
	         System.out.println("Mattina");
	     }
	     else if (currentTime >= 1200 && currentTime <= 1759) {
	         System.out.println("Pomeriggio");
	     }
	     else if (currentTime >= 1800 && currentTime <= 2259) {
	         System.out.println("Sera");
	     }
	     else {
	         System.out.println("Notte");
	     }
	
	}
}
