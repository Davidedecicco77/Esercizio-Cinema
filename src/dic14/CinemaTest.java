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
		
		input.close();
		System.exit(0);

	}

}
