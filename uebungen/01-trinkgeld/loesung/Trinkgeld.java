import java.util.Locale;
import java.util.Scanner;

public class Trinkgeld {

    public static void main(String[] args) {
        Scanner eingabe = new Scanner(System.in).useLocale(Locale.GERMANY);
        double betrag = eingabe.nextDouble();
        int prozent = eingabe.nextInt();
        int personen = eingabe.nextInt();

        // In ganzen Cent rechnen: double kann Werte wie 0,1 nicht genau speichern.
        // Aus 7,00 Euro plus 10 Prozent würden beim Aufrunden sonst 7,71 statt 7,70 Euro.
        long cent = Math.round(betrag * 100);
        long gesamt = cent * (100 + prozent); // in Hundertstel Cent, damit nichts verloren geht
        long teiler = 100L * personen;

        // Ganzzahlige Division rundet ab. Mit (teiler - 1) obendrauf rundet sie auf.
        long proPerson = (gesamt + teiler - 1) / teiler;

        System.out.printf("Jede Person zahlt %d,%02d Euro.%n", proPerson / 100, proPerson % 100);
    }
}
