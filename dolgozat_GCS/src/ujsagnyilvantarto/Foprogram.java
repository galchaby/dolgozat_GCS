package ujsagnyilvantarto;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Foprogram {

	public static void main(String[] args) {
		List<Ujsag> ujsagok = new ArrayList<>();
		
		try (BufferedReader reader = new BufferedReader(new FileReader("ujsagok.csv"))) {
			String sor;
			while ((sor = reader.readLine()) != null) {
				String[] mezok = sor.split("-");
				String tipus = mezok[0];
				String nev = mezok[1];
				String kiado = mezok[2];
				int ar = Integer.parseInt(mezok[3]);
					
				switch (tipus.toLowerCase()) {
					case "ujsag":
						ujsagok.add(new Ujsag(nev, kiado,ar));
						break;
					case "napilap":
						int hetiMegjelenes = Integer.parseInt(mezok[4]);
						ujsagok.add(new Napilap(nev, kiado, ar, hetiMegjelenes));
						break;
					case "hetilap":
						int hetNapja = Integer.parseInt(mezok[4]);
						ujsagok.add(new Hetilap(nev,kiado,ar, hetNapja));
						break;
					default:
						System.out.println("Ismeretlen típus: " + tipus);
				}
			}
		} catch (IOException e) {
			System.out.println("Hiba a fájl olvasásakor: " + e.getMessage());
		}
		
		// Ellenőrzés
		for (Ujsag u : ujsagok) {
			System.out.println(u);
		}
		
		// Feladat IV. → Listázza ki az összes hetilapot az összes ismert tárolt adatával
		System.out.println("\nHetilapok:");
		for (Ujsag u : ujsagok) {
		    if (u instanceof Hetilap) {
		        System.out.println(u);
		    }
		}
		
		// Feladat V. → Listázza ki azon napilapok minden tárolt adatát, melyek legalább hatszor megjelennek egy héten.
		System.out.println("\nHeti legalább 6-szor megjelenő napilapok:");
		for (Ujsag u : ujsagok) {
		    if (u instanceof Napilap) {
		        Napilap n = (Napilap) u;
		        if (n.getHetiMegjelenes() >= 6) {
		            System.out.println(n);
		        }
		    }
		}
		
		// Feladat VI. → Írja ki az összes általános újság darabszámát
		int altalanosDb = 0;
		for (Ujsag u : ujsagok) {
		    if (u.getClass() == Ujsag.class) {
		        altalanosDb++;
		    }
		}
		System.out.println("\nÁltalános újságok darabszáma: " + altalanosDb);
		
		// Feladat VII. → Írja ki a legdrágább sajtótermék megnevezését és áfatartalmát
		Ujsag legdragabb = null;
		for (Ujsag u : ujsagok) {
		    if (legdragabb == null || u.getAr() > legdragabb.getAr()) {
		        legdragabb = u;
		    }
		}

		if (legdragabb != null) {
		    System.out.printf("\nLegdrágább sajtótermék: %s, Áfatartalom: %.2f Ft\n",
		                      legdragabb.getMegnevezes(),
		                      legdragabb.afaTartalomSzamit());
		}
		
		// Feladat VIII. → Írja ki a fájlban található első napilap megnevezését és heti költségét
		for (Ujsag u : ujsagok) {
		    if (u instanceof Napilap) {
		        Napilap n = (Napilap) u;
		        System.out.printf("\nElső napilap: %s, Heti költsége: %d Ft\n",
		                          n.getMegnevezes(),
		                          n.hetiArkalkulacio());
		        break;
		    }
		}
	}

}