package dic11;

public class Registrazione {
	private int canale;
	private int anno;
	private int mese;
	private int giorno;
	private int ora;
	private int minuto;
	private int durataMinuti;
	
	public boolean setCanale(int canale) {
		if (canale >= 1 && canale <= 999) {
			this.canale = canale;
			return true;
		} else {
			System.out.println("Errore: canale deve essere tra 1 e 999");
			return false;
		}
	}
	
	public boolean setAnno(int anno) {
		if (anno >= 2026) {
			this.anno = anno;
			return true;
		} else {
			System.out.println("Errore: anno non valido");
			return false;
		}
	}
	
	public boolean setMese(int mese) {
		if (mese >=1 && mese <= 12) {
			this.mese = mese;
			return true;
		} else {
			System.out.println("Errore: mese deve essere tra 1 e 12");
			return false;
		}
	}
	
	public boolean setGiorno(int giorno) {
		int maxGiorni = 31;
		if (mese == 4 || mese == 6 || mese == 9 || mese == 11) {
			maxGiorni = 30;
		} else if (mese == 2) {
			if((anno % 4 == 0 && anno % 100 != 0) || anno % 400 == 0) {
				maxGiorni = 29;
			} else {
				maxGiorni = 28;
			}
		}
		if (giorno >= 1 && giorno <= maxGiorni) {
			this.giorno = giorno;
			return true;
		} else {
			System.out.println("Errore: giorno non valido per questo mese/anno");
			return false;
		}
	}
	
	public boolean setOra(int ora) {
		if (ora >= 0 && ora <= 23) {
			this.ora = ora;
			return true;
		} else {
			System.out.println("Errore: ora deve essere tra 0 e 23");
			return false;
		}
	}
	
	public boolean setMinuto(int minuto) {
		if (minuto >= 0 && minuto <= 59) {
			this.minuto = minuto;
			return true;
		} else {
			System.out.println("Errore: minuto deve essere tra 0 e 59");
			return false;
		}
	}
	
	public boolean setDurataMinuti(int durataMinuti) {
		if (durataMinuti >= 0 && durataMinuti <= 720) {
			this.durataMinuti = durataMinuti;
			return true;
		} else {
			System.out.println("Errore: la durata deve essere tra 0 e 720");
			return false;
		}
	}
	
	public int getCanale() {
		return canale;
	}
	
	public int getAnno() {
		return anno;
	}
	
	public int getMese() {
		return mese;
	}
	
	public int getGiorno() {
		return giorno;
	}
	public int getOra() {
		return ora;
	}
	
	public int getMinuto() {
		return minuto;
	}
	
	public int getDurataMinuti() {
		return durataMinuti;
	}
	
	public void stampa() {
		System.out.println("Registrazione pianificata:");
		System.out.println("Canale: " + getCanale());
		System.out.println("Inizio: " + getGiorno() + "/" + getMese() + "/" + getAnno() + " alle " + getOra() + ":" + getMinuto());
		System.out.println("Durata: " + getDurataMinuti() + " minuti");
	}
}
