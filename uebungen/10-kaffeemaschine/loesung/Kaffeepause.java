import java.util.Scanner;

public class Kaffeepause {

    public static void main(String[] args) {
        Scanner eingabe = new Scanner(System.in);
        Kaffeemaschine maschine = new Kaffeemaschine();

        String befehl = eingabe.next();
        while (!befehl.equals("ende")) {
            switch (befehl) {
                case "espresso" -> System.out.println(maschine.bruehe("Espresso", 40, 8));
                case "kaffee" -> System.out.println(maschine.bruehe("Kaffee", 200, 12));
                case "wasser" -> maschine.fuelleWasserAuf();
                case "bohnen" -> maschine.fuelleBohnenAuf();
                default -> System.out.println("Unbekannt: " + befehl);
            }
            befehl = eingabe.next();
        }
        System.out.println("Rest: " + maschine);
    }
}

class Kaffeemaschine {

    private static final int WASSERTANK = 1000;
    private static final int BOHNENFACH = 100;

    // private: Den Vorrat ändert nur die Maschine selbst.
    private int wasser = WASSERTANK;
    private int bohnen = BOHNENFACH;

    String bruehe(String getraenk, int brauchtWasser, int brauchtBohnen) {
        if (wasser < brauchtWasser) {
            return "Wasser fehlt";
        }
        if (bohnen < brauchtBohnen) {
            return "Bohnen fehlen";
        }
        wasser -= brauchtWasser;
        bohnen -= brauchtBohnen;
        return getraenk + " fertig";
    }

    void fuelleWasserAuf() {
        wasser = WASSERTANK;
    }

    void fuelleBohnenAuf() {
        bohnen = BOHNENFACH;
    }

    @Override
    public String toString() {
        return wasser + " ml Wasser, " + bohnen + " g Bohnen";
    }
}
