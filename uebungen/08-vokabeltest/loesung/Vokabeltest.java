import java.util.Scanner;

public class Vokabeltest {

    public static void main(String[] args) {
        Scanner eingabe = new Scanner(System.in);
        int anzahl = Integer.parseInt(eingabe.nextLine().strip());

        int richtig = 0;
        for (int i = 0; i < anzahl; i++) {
            // Das -1 behält auch eine leere Antwort am Ende der Zeile.
            String[] teile = eingabe.nextLine().split(";", -1);
            if (stimmt(teile[1], teile[2])) {
                richtig++;
            } else {
                System.out.println(teile[0] + " = " + teile[1]);
            }
        }
        System.out.println(richtig + " von " + anzahl + " richtig");
    }

    static boolean stimmt(String loesung, String antwort) {
        return loesung.equalsIgnoreCase(antwort.strip());
    }
}
