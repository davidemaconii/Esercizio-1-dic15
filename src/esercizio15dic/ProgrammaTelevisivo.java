package esercizio15dic;
import java.util.Scanner;
public class ProgrammaTelevisivo {
	
	private int canaleTelevisivo;
	private int anno;
	private int mese;
	private int giorno;
	private int ora;
	private int minuti;
	private int durataRegistrazione;
	Scanner inputNumeri = new Scanner(System.in);
	
	public void setRegistraCanale(int canaleTelevisivo) {
		
		boolean ancora = true;
		
		do {
			if (canaleTelevisivo >= 1 && canaleTelevisivo <= 35) {
				
				this.canaleTelevisivo = canaleTelevisivo;
				ancora = false;
				
			} else if (canaleTelevisivo == 75 || canaleTelevisivo == 77 || canaleTelevisivo == 78 || canaleTelevisivo == 82 || canaleTelevisivo == 88 || canaleTelevisivo == 94 || canaleTelevisivo == 99) {
				
				this.canaleTelevisivo = canaleTelevisivo;
				ancora = false;
				
			} else {
				
				System.out.println("Canale inserito non valido!");
				System.out.println("Inserire un canale valido: ");
				
				canaleTelevisivo = inputNumeri.nextInt();
			}
		} while(ancora);
	}
	public int getRegistraCanale() {
		return canaleTelevisivo;
	}
	public void setAnnoRegistrazione(int anno) {
		
		boolean ancora = true;
		
		do {
			if (anno >= 2026 && anno <= 2040) {
				this.anno = anno;
				ancora = false;
				
			} else {
				
				System.out.println("Anno inserito non valido!");
				System.out.println("Inserire un anno valido: ");
				
				anno = inputNumeri.nextInt();
			}
		} while(ancora);
	}
	
	public int getAnnoRegistrazione() {
		return anno;
	}
	
	public void setMeseRegistrazione(int mese) {
	
		boolean ancora = true;
		
		do {
			if (mese >= 1 && mese <= 12) {
				
				this.mese = mese;
				ancora = false;
			} else {
				
				System.out.println("Mese inserito non valido!");
				System.out.println("Inserire un mese valido: ");
				
				mese = inputNumeri.nextInt();
			}
		} while(ancora);
	}
	
	public int getMeseRegistrazione() {
		return mese;
	}
	
	public void setGiornoRegistrazione(int giorno) {
		
		boolean ancora = true;
		
		do {
			if ((getMeseRegistrazione() == 1 ||
				 getMeseRegistrazione()  == 3 ||
				 getMeseRegistrazione()  == 5 ||
				 getMeseRegistrazione() == 7 ||
				 getMeseRegistrazione()  == 8 ||
				 getMeseRegistrazione()  == 10||
				 getMeseRegistrazione()  == 12) &&
				giorno >= 1 && giorno <=31) {
				
				this.giorno = giorno;
				ancora = false;
				
			} else if ((getMeseRegistrazione()  == 4 ||
					    getMeseRegistrazione()  == 6 ||
						getMeseRegistrazione()  == 9 ||
						getMeseRegistrazione()  == 11) &&
					   giorno >=1 && giorno <= 30) {
			
					this.giorno = giorno;
					ancora = false;
					
			} else if (getMeseRegistrazione() == 2 && giorno >=1 && giorno <=28) {
				
				this.giorno = giorno;
				ancora = false;	
				
			} else {
				
				System.out.println("Giorno inserito non valido!");
				System.out.println("Inserire un giorno valido: ");
			
				giorno = inputNumeri.nextInt();	 
			}
		} while(ancora);
	}
	public int getGiornoRegistrazione() {
		return giorno;
	}
	
	public void setOraRegistrazione(int ora) {
		
		boolean ancora = true;
		
		do {
			if (ora >= 0 && ora <= 23) {
				
				this.ora = ora;
				ancora = false;
				
			} else {
				
				System.out.println("Ora inserita non valido!");
				System.out.println("Inserire un'ora valida: ");
			
				ora = inputNumeri.nextInt();	 
			}
				
		} while(ancora);
	}
	public int getOraRegistrazione() {
		return ora;	
	}
	public void setMinutiRegistrazione(int minuti) {
		
		boolean ancora = true;
		
		do {
			if (minuti >= 0 && minuti <= 59) {
				
				this.minuti = minuti;
				ancora = false;
			} else {
				
				System.out.println("Minuti inseriti non validi!");
				System.out.println("Inserire dei minuti validi: ");
			
				minuti = inputNumeri.nextInt();
			}
		} while(ancora);
	}
	public int getMinutiRegistrazione() {
		return minuti;
	}
	
	public void setDurataRegistrazione(int durataRegistrazione) {
		
		boolean ancora = true;
		
		do {
			if (durataRegistrazione >0 && durataRegistrazione <=360) {
				
				this.durataRegistrazione = durataRegistrazione;
				ancora = false;
				
			} else {
				
				System.out.println("Durata inserita non valida!");
				System.out.println("Inserire una durata massima di 360 minuti: ");
			
				durataRegistrazione = inputNumeri.nextInt();
			
			} 
		} while(ancora);
	}
	public int getDurataRegistrazione() {
		
		return durataRegistrazione;
	}
}