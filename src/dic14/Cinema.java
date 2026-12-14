package dic14;

import java.util.ArrayList;

public class Cinema {
	private int totaleSpettatori;
	private ArrayList<Integer> zonaSinistra;
	private ArrayList<Integer> zonaCentrale;
	private ArrayList<Integer> zonaDestra;
	private ArrayList<Integer> listaAttesa;
	
	
	public Cinema() {
		this.totaleSpettatori = 0;
		this.zonaSinistra = new ArrayList<>();
		this.zonaCentrale = new ArrayList<>();
		this.zonaDestra = new ArrayList<>();
		this.listaAttesa = new ArrayList<>();
	}
		
	public int getTotaleSpettatori() {
		return totaleSpettatori;
	}
	
	public ArrayList<Integer> getZonaSinistra() {
		return zonaSinistra;
	}
	
	public ArrayList<Integer> getZonaCentrale() {
		return zonaCentrale;
	}
	
	public ArrayList<Integer> getZonaDestra() {
		return zonaDestra;
	}
	
	public ArrayList<Integer> getListaAttesa() {
		return listaAttesa;
	}
	
	public void setTotaleSpettatori(int totale) {
		if (totale < 0) {
			System.out.println("Errore: valore inesistente. Il numero non può essere negativo!");
			this.totaleSpettatori = -1;
		} else {
			this.totaleSpettatori = totale;
		}
	}
	
	public void generaBiglietti() {
		if (getTotaleSpettatori() < 0) {
			return;
		}
		
		int daFarEntrare = getTotaleSpettatori();
		if (daFarEntrare > 300) {
			daFarEntrare = 300;
		}
		
		for (int i = 1; i <= daFarEntrare; i++) {
			if (i % 3 == 1) {
				getZonaCentrale().add(i);
			} else if (i % 3 == 2) {
				getZonaSinistra().add(i);
			} else {
				getZonaDestra().add(i);
			}
		}
		
		if (getTotaleSpettatori() > 300) {
			for (int i = 301; i <= getTotaleSpettatori(); i++) {
				getListaAttesa().add(i);
			}
			
			System.out.println("Sala piena! Sono entrati 300 spettatori.");
			System.out.println("I restanti " + getListaAttesa().size() + " spettatori sono in lista d'attesa fuori dalla sala");
		}
	}
	
	public void stampaSpettacolo() {
		if (getTotaleSpettatori() < 0) {
			System.out.println("Valore inesistente: nessun biglietto assegnato");
			return;
		}
		
		System.out.print("Zona sinistra: ");
		for (int i = 0; i < getZonaSinistra().size(); i++) {
			System.out.print(getZonaSinistra().get(i) + " "); 
		}
		System.out.println();
		
		System.out.print("Zona centrale: ");
		for (int i = 0; i < getZonaCentrale().size(); i++) {
			System.out.print(getZonaCentrale().get(i) + " ");
		}
		System.out.println();
		
		System.out.print("Zona destra: ");
		for (int i = 0; i < getZonaDestra().size(); i++) {
			System.out.print(getZonaDestra().get(i) + " ");
		}
		System.out.println();
		
		if (!getListaAttesa().isEmpty()) {
			System.out.println("Lista d'attesa: ");
			for (int i = 0; i < getListaAttesa().size(); i++) {
				System.out.print(getListaAttesa().get(i) + " ");
			}
			
			System.out.println();
		}
		
	}
	
}
	
	