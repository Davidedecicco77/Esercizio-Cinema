package dic14;

import java.util.Scanner;

public class CinemaTest {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		Cinema cinema = new Cinema();
		
		System.out.print("Quanti spettatori? ");
		
		int totale = input.nextInt();
		cinema.setTotaleSpettatori(totale);
		
		cinema.generaBiglietti();
		cinema.stampaSpettacolo();
		
		if (cinema.getTotaleSpettatori() >= 0) {
			System.out.println("Totale spettatori inseriti: " + cinema.getTotaleSpettatori());
			System.out.println("Spettatori in sala: " + (cinema.getZonaSinistra().size() + cinema.getZonaCentrale().size() + cinema.getZonaDestra().size()));
			System.out.println("Spettatori in lista d'attesa: " + cinema.getListaAttesa().size());
		}
		
		input.close();
		System.exit(0);

	}

}
