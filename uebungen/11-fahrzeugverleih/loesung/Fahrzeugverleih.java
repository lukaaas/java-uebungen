import java.util.Scanner;

public class Fahrzeugverleih {

    public static void main(String[] args) {
        Scanner eingabe = new Scanner(System.in);
        int fahrten = eingabe.nextInt();

        int summe = 0;
        for (int i = 0; i < fahrten; i++) {
            String art = eingabe.next();
            int minuten = eingabe.nextInt();
            int preis = fahrzeug(art).preis(minuten);
            System.out.println(art + ": " + inEuro(preis));
            summe += preis;
        }
        System.out.println("Summe: " + inEuro(summe));
    }

    /** Nur hier steht, welche Arten es gibt. Der Rest des Programms kennt nur "Fahrzeug". */
    static Fahrzeug fahrzeug(String art) {
        return switch (art) {
            case "fahrrad" -> new Fahrrad();
            case "lastenrad" -> new Lastenrad();
            case "roller" -> new Roller();
            default -> throw new IllegalArgumentException("Unbekanntes Fahrzeug: " + art);
        };
    }

    static String inEuro(int cent) {
        return String.format("%d,%02d Euro", cent / 100, cent % 100);
    }
}

abstract class Fahrzeug {

    /** Preis in Cent. */
    abstract int preis(int minuten);
}

class Fahrrad extends Fahrzeug {

    @Override
    int preis(int minuten) {
        int halbeStunden = (minuten + 29) / 30; // rundet angefangene halbe Stunden auf
        return halbeStunden * 150;
    }
}

class Lastenrad extends Fahrrad {

    @Override
    int preis(int minuten) {
        return super.preis(minuten) + 400;
    }
}

class Roller extends Fahrzeug {

    @Override
    int preis(int minuten) {
        return 100 + minuten * 19;
    }
}
