package esercizio15dic;

public class RettangoloTest {

    public static void main(String[] args) {

        Rettangolo rettangolo1 = new Rettangolo();

        rettangolo1.impostaDimensioni(6, 4);

        System.out.println("PRIMO RETTANGOLO");

        rettangolo1.calcolaArea();

        rettangolo1.disegnaRettangolo();

        System.out.println();

        Rettangolo rettangolo2 = new Rettangolo(8, 3);

        System.out.println("SECONDO RETTANGOLO");

        rettangolo2.calcolaArea();

        rettangolo2.disegnaRettangolo();
    }
}