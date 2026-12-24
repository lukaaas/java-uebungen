import java.util.Scanner;

public class Altersabfrage {

    public static void main(String[] args) {
        Scanner eingabe = new Scanner(System.in);
        while (eingabe.hasNextLine()) {
            String zeile = eingabe.nextLine().strip();
            try {
                int alter = Integer.parseInt(zeile);
                if (alter >= 0 && alter <= 120) {
                    System.out.println("Alter: " + alter);
                    return; // fertig, die restliche Eingabe spielt keine Rolle mehr
                }
                System.out.println("Nicht zwischen 0 und 120: " + alter);
            } catch (NumberFormatException e) {
                System.out.println("Keine Zahl: " + zeile);
            }
        }
        System.out.println("Abgebrochen");
    }
}
