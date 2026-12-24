import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Bestenliste {

    record Eintrag(String name, int punkte) { }

    public static void main(String[] args) {
        Scanner eingabe = new Scanner(System.in);
        int anzahl = eingabe.nextInt();

        List<Eintrag> liste = new ArrayList<>();
        for (int i = 0; i < anzahl; i++) {
            liste.add(new Eintrag(eingabe.next(), eingabe.nextInt()));
        }
        liste.sort(Comparator.comparingInt(Eintrag::punkte).reversed().thenComparing(Eintrag::name));

        int platz = 0;
        for (int i = 0; i < liste.size(); i++) {
            Eintrag eintrag = liste.get(i);
            // Bei Gleichstand bleibt der Platz stehen, sonst zählt die Stelle in der Liste.
            if (i == 0 || eintrag.punkte() < liste.get(i - 1).punkte()) {
                platz = i + 1;
            }
            System.out.println(platz + ". " + eintrag.name() + " " + eintrag.punkte());
        }
    }
}
