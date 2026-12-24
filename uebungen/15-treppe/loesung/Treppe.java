import java.util.Scanner;

public class Treppe {

    public static void main(String[] args) {
        int stufen = new Scanner(System.in).nextInt();
        System.out.println(wege(stufen, new long[stufen + 1]));
    }

    static long wege(int stufen, long[] gemerkt) {
        if (stufen < 0) {
            return 0; // über das Ziel hinaus
        }
        if (stufen == 0) {
            return 1; // genau angekommen
        }
        // Jede Treppe nur einmal berechnen. Ohne das Feld würden 70 Stufen viele Jahre dauern.
        if (gemerkt[stufen] == 0) {
            gemerkt[stufen] = wege(stufen - 1, gemerkt)
                    + wege(stufen - 2, gemerkt)
                    + wege(stufen - 3, gemerkt);
        }
        return gemerkt[stufen];
    }
}
