import java.util.Scanner;

public class Passwort {

    public static void main(String[] args) {
        // nextLine() statt next(), denn ein Passwort darf auch Leerzeichen enthalten.
        String passwort = new Scanner(System.in).nextLine();

        boolean gross = false;
        boolean klein = false;
        boolean ziffer = false;

        for (int i = 0; i < passwort.length(); i++) {
            char c = passwort.charAt(i);
            if (c >= 'A' && c <= 'Z') {
                gross = true;
            } else if (c >= 'a' && c <= 'z') {
                klein = true;
            } else if (c >= '0' && c <= '9') {
                ziffer = true;
            }
        }

        boolean lang = passwort.length() >= 10;

        if (!lang) {
            System.out.println("Fehlt: mindestens 10 Zeichen");
        }
        if (!gross) {
            System.out.println("Fehlt: Buchstabe A-Z");
        }
        if (!klein) {
            System.out.println("Fehlt: Buchstabe a-z");
        }
        if (!ziffer) {
            System.out.println("Fehlt: Ziffer");
        }
        if (lang && gross && klein && ziffer) {
            System.out.println("Passwort ist okay.");
        }
    }
}
