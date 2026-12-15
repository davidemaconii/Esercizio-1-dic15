package esercizio15dic;

	public class Rettangolo {
	
	    int base;
	    int altezza;
	
	    public Rettangolo() {
	
	 }
	
	   public Rettangolo(int base, int altezza) {
	        this.base = base;
	        this.altezza = altezza;
	   } 
	
	    public void impostaDimensioni(int base, int altezza) {
	        this.base = base;
	        this.altezza = altezza;
	    }
	
	    public void calcolaArea() {
	        int area = base * altezza;
	        System.out.println("Area del rettangolo: " + area);
	    }
	
	    public void disegnaRettangolo() {
	
	        for (int i = 0; i < altezza; i++) {
	
	            for (int j = 0; j < base; j++) {
	                System.out.print("* ");
	            }
	
	            System.out.println();
	        }
	    }
	}