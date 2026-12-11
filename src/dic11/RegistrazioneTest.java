package dic11;

import java.util.Scanner;

public class RegistrazioneTest {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		Registrazione r = new Registrazione();
		
		System.out.println("Numero canale (1-999): ");
		r.setCanale(input.nextInt());
		
		System.out.println("Anno: ");
		r.setAnno(input.nextInt());
		
		System.out.println("Mese (1-12): ");
		r.setMese(input.nextInt());
		
		System.out.println("Giorno: ");
		r.setGiorno(input.nextInt());
		
		System.out.println("Ora (0-23): ");
		r.setOra(input.nextInt());
		
		System.out.println("Minuto (0-59): ");
		r.setMinuto(input.nextInt());
		
		System.out.println("Durata in minuti: ");
		r.setDurataMinuti(input.nextInt());
		
		System.out.println();
		r.stampa();
		
		input.close();
		System.exit(0);

	}

}
