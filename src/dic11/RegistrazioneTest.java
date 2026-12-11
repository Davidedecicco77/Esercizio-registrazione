package dic11;

import java.util.Scanner;

public class RegistrazioneTest {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		Registrazione r = new Registrazione();
		
		do {
            System.out.println("Canale (1-999): ");
        } while (!r.setCanale(input.nextInt()));

        do {
            System.out.println("Anno: ");
        } while (!r.setAnno(input.nextInt()));

        do {
            System.out.println("Mese (1-12): ");
        } while (!r.setMese(input.nextInt()));

        do {
            System.out.println("Giorno: ");
        } while (!r.setGiorno(input.nextInt()));

        do {
            System.out.println("Ora (0-23): ");
        } while (!r.setOra(input.nextInt()));

        do {
            System.out.println("Minuto (0-59): ");
        } while (!r.setMinuto(input.nextInt()));

        do {
            System.out.println("Durata in minuti: ");
        } while (!r.setDurataMinuti(input.nextInt()));
		
		System.out.println();
		r.stampa();
		
		input.close();
		System.exit(0);

	}

}
