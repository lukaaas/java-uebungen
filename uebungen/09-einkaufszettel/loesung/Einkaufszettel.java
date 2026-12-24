import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class Einkaufszettel {

    public static void main(String[] args) {
        Scanner eingabe = new Scanner(System.in);
        int eintraege = eingabe.nextInt();

        Map<String, Integer> zettel = new TreeMap<>(); // sortiert die Produkte alphabetisch
        for (int i = 0; i < eintraege; i++) {
            int menge = eingabe.nextInt();
            String produkt = eingabe.next();
            zettel.put(produkt, zettel.getOrDefault(produkt, 0) + menge);
        }

        for (Map.Entry<String, Integer> eintrag : zettel.entrySet()) {
            System.out.println(eintrag.getValue() + " x " + eintrag.getKey());
        }
        System.out.println("Produkte: " + zettel.size());
    }
}
