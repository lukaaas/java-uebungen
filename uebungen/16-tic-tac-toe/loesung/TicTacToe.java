import java.util.Arrays;
import java.util.Scanner;

public class TicTacToe {

    static final char FREI = '.';

    public static void main(String[] args) {
        Scanner eingabe = new Scanner(System.in);
        int zuege = eingabe.nextInt();

        char[][] brett = new char[3][3];
        for (char[] zeile : brett) {
            Arrays.fill(zeile, FREI);
        }

        char spieler = 'X';
        char gewinner = FREI;
        int belegt = 0;
        for (int i = 0; i < zuege && gewinner == FREI; i++) {
            int feld = eingabe.nextInt();
            int zeile = (feld - 1) / 3;
            int spalte = (feld - 1) % 3;
            if (brett[zeile][spalte] != FREI) {
                System.out.println("Feld " + feld + " ist belegt");
                continue; // ohne Wechsel: dieselbe Seite ist noch einmal dran
            }
            brett[zeile][spalte] = spieler;
            belegt++;
            if (hatGewonnen(brett, spieler)) {
                gewinner = spieler;
            }
            spieler = spieler == 'X' ? 'O' : 'X';
        }

        for (char[] zeile : brett) {
            System.out.println(zeile[0] + " " + zeile[1] + " " + zeile[2]);
        }
        if (gewinner != FREI) {
            System.out.println(gewinner + " gewinnt");
        } else if (belegt == 9) {
            System.out.println("Unentschieden");
        } else {
            System.out.println("Noch nicht fertig");
        }
    }

    static boolean hatGewonnen(char[][] b, char s) {
        for (int i = 0; i < 3; i++) {
            boolean waagerecht = b[i][0] == s && b[i][1] == s && b[i][2] == s;
            boolean senkrecht = b[0][i] == s && b[1][i] == s && b[2][i] == s;
            if (waagerecht || senkrecht) {
                return true;
            }
        }
        boolean nachUnten = b[0][0] == s && b[1][1] == s && b[2][2] == s;
        boolean nachOben = b[2][0] == s && b[1][1] == s && b[0][2] == s;
        return nachUnten || nachOben;
    }
}
