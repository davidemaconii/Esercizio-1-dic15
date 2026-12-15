package esercizio15dic;
import java.util.Scanner;
public class ProgrammaTelevisivoTest {

	public static void main(String[] args) {
		ProgrammaTelevisivo mioProgrammaTelevisivo = new ProgrammaTelevisivo();
		Scanner inputNumeri = new Scanner(System.in);
		
		System.out.println("Inserisci il canale televisivo desiderato: ");
		mioProgrammaTelevisivo.setRegistraCanale(inputNumeri.nextInt());
		
		System.out.println("Inserisci l'anno di inizio registrazione: ");
		mioProgrammaTelevisivo.setAnnoRegistrazione(inputNumeri.nextInt());;
		
		System.out.println("Inserisci il mese di inizio registrazione: ");
		mioProgrammaTelevisivo.setMeseRegistrazione(inputNumeri.nextInt());;
		
		System.out.println("Inserisci il giorno di inizio registrazione: ");
		mioProgrammaTelevisivo.setGiornoRegistrazione(inputNumeri.nextInt());;
		
		System.out.println("Inserisci l'ora di inizio registrazione: ");
		mioProgrammaTelevisivo.setOraRegistrazione(inputNumeri.nextInt());;
		
		System.out.println("Inserisci il minuto di inizio registrazione: ");
		mioProgrammaTelevisivo.setMinutiRegistrazione(inputNumeri.nextInt());;
		
		System.out.println("Inserisci la durata di registrazione in minuti: ");
		mioProgrammaTelevisivo.setDurataRegistrazione(inputNumeri.nextInt());;
		
		System.out.println("Hai registrato il canale televisivo: " + mioProgrammaTelevisivo.getRegistraCanale());
		
		System.out.println("Inizio registrazione: " + mioProgrammaTelevisivo.getAnnoRegistrazione()+ "-" + mioProgrammaTelevisivo.getMeseRegistrazione() + "-" + mioProgrammaTelevisivo.getGiornoRegistrazione() + " " + mioProgrammaTelevisivo.getOraRegistrazione() + ":" + mioProgrammaTelevisivo.getMinutiRegistrazione());
		
		System.out.println("Durata registrazione:  " + mioProgrammaTelevisivo.getDurataRegistrazione());
		
		inputNumeri.close();
        System.exit(0);
	}
}
