import java.util.Scanner;

public class Geheimschrift {

    public static void main(String[] args) {
        Scanner eingabe = new Scanner(System.in);
        int stellen = Integer.parseInt(eingabe.nextLine());
        String text = eingabe.nextLine();

        StringBuilder ergebnis = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            ergebnis.append(verschieben(text.charAt(i), stellen));
        }
        System.out.println(ergebnis);
    }

    static char verschieben(char zeichen, int stellen) {
        if (zeichen >= 'a' && zeichen <= 'z') {
            return (char) ('a' + Math.floorMod(zeichen - 'a' + stellen, 26));
        }
        if (zeichen >= 'A' && zeichen <= 'Z') {
            return (char) ('A' + Math.floorMod(zeichen - 'A' + stellen, 26));
        }
        return zeichen; // Ziffern, Leerzeichen und Satzzeichen
    }
}
