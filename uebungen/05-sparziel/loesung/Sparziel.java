import java.util.Scanner;

public class Sparziel {

    static final int GESCHENK = 50;

    public static void main(String[] args) {
        Scanner eingabe = new Scanner(System.in);
        int gespart = eingabe.nextInt();
        int rate = eingabe.nextInt();
        int ziel = eingabe.nextInt();

        int monat = 0;
        while (gespart < ziel) {
            monat++;
            gespart += rate;
            if (monat % 12 == 0) {
                gespart += GESCHENK;
            }
        }

        if (monat == 0) {
            System.out.println("Das Ziel ist schon erreicht.");
        } else {
            String einheit = monat == 1 ? " Monat: " : " Monaten: ";
            System.out.println("Nach " + monat + einheit + gespart + " Euro");
        }
    }
}
