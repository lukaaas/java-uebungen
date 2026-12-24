import java.util.Scanner;

public class Parkautomat {

    static final int[] STUECKE = {10, 5, 2, 1};

    public static void main(String[] args) {
        Scanner eingabe = new Scanner(System.in);
        int preis = preis(eingabe.nextInt());
        int rest = eingabe.nextInt() - preis;

        System.out.println("Preis: " + preis + " Euro");
        if (rest < 0) {
            System.out.println("Noch offen: " + -rest + " Euro");
        } else {
            gibRueckgeld(rest);
        }
    }

    static int preis(int minuten) {
        if (minuten <= 30) {
            return 0;
        }
        int stunden = (minuten + 59) / 60; // rundet angefangene Stunden auf
        return Math.min(stunden * 2, 15);
    }

    /** Das größte Stück zuerst: Bei 10, 5, 2 und 1 Euro ergibt das immer die wenigsten Teile. */
    static void gibRueckgeld(int rest) {
        for (int stueck : STUECKE) {
            int anzahl = rest / stueck;
            if (anzahl > 0) {
                System.out.println(anzahl + " x " + stueck + " Euro");
            }
            rest = rest % stueck;
        }
    }
}
