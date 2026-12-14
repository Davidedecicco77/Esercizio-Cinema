package dic14;

public class Cinema {
	private int totaleSpettatori;
	private int [] zonaSinistra;
	private int [] zonaCentrale;
	private int [] zonaDestra;
	
	private int contaSinistra;
	private int contaCentrale;
	private int contaDestra;
	
	public Cinema() {
		zonaSinistra = new int [100];
		zonaCentrale = new int [100];
		zonaDestra = new int [100];
		contaSinistra = 0;
		contaCentrale = 0;
		contaDestra = 0;
	}
	
	public void setTotaleSpettatori(int totale) {
		if (totale < 0) {
			System.out.println("Errore: il numero di spettatori non può essere negativo!");
			this.totaleSpettatori = -1;
		} else if (totale > 300) {
			System.out.println("La sala ha solo 300 posti disponibili!");
			this.totaleSpettatori = -1;
		} else {
			this.totaleSpettatori = totale;
		}
	}
	
	public int getTotaleSpettatori() {
		return totaleSpettatori;
	}
	
	public void generaBiglietti() {
		if (totaleSpettatori < 0) {
			return;
		}
		for (int biglietto = 1; biglietto <= totaleSpettatori; biglietto++) {
			int resto = biglietto % 3;
			
			if (resto == 1) {
				zonaCentrale[contaCentrale] = biglietto;
				contaCentrale++;
			} else if (resto == 2) {
				zonaSinistra[contaSinistra] = biglietto;
				contaSinistra++;
			} else {
				zonaDestra[contaDestra] = biglietto;
				contaDestra++;
			}
		}
	}
	
	public void stampaSpettacolo() {
		if (totaleSpettatori < 0) {
			System.out.println("Valore inesistente, nessun biglietto assegnato.");
			return;
		}
		
		System.out.print("Zona sinistra: ");
		for (int i = 0; i < contaSinistra; i++) {
			System.out.print(zonaSinistra[i] + " ");
		}
		
		System.out.println();
		
		System.out.print("Zona centrale: ");
		for (int i= 0; i < contaCentrale; i++) {
			System.out.print(zonaCentrale[i] + " ");
		}
		
		System.out.println();
		
		System.out.print("Zona destra: ");
		for (int i = 0; i < contaDestra; i++) {
			System.out.print(zonaDestra[i] + " ");
		}
		
		System.out.println();
		
		System.out.println("Assegnati " + contaSinistra + " posti a sinistra, " + contaCentrale + " posti al centro, " + contaDestra + " posti a destra: " + "totale " + totaleSpettatori + " spettatori.");
	}
}
