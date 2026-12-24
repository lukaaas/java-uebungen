import java.util.Scanner;

public class Playlist {

    public static void main(String[] args) {
        Scanner eingabe = new Scanner(System.in);
        int[] sekunden = new int[eingabe.nextInt()];
        for (int i = 0; i < sekunden.length; i++) {
            sekunden[i] = inSekunden(eingabe.next());
        }

        int gesamt = 0;
        int rekord = 0; // Stelle im Feld, nicht die Länge
        for (int i = 0; i < sekunden.length; i++) {
            gesamt += sekunden[i];
            // Nur ">" und nicht ">=", damit bei Gleichstand der erste Song gewinnt.
            if (sekunden[i] > sekunden[rekord]) {
                rekord = i;
            }
        }

        System.out.printf("Gesamt: %d:%02d:%02d%n", gesamt / 3600, gesamt / 60 % 60, gesamt % 60);
        System.out.printf("Rekord: Song %d mit %d:%02d%n", rekord + 1, sekunden[rekord] / 60, sekunden[rekord] % 60);
    }

    static int inSekunden(String zeit) {
        String[] teile = zeit.split(":");
        return Integer.parseInt(teile[0]) * 60 + Integer.parseInt(teile[1]);
    }
}
