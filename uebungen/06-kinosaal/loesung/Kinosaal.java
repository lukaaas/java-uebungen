import java.util.Scanner;

public class Kinosaal {

    public static void main(String[] args) {
        Scanner eingabe = new Scanner(System.in);
        boolean[][] belegt = new boolean[eingabe.nextInt()][eingabe.nextInt()];

        int buchungen = eingabe.nextInt();
        for (int i = 0; i < buchungen; i++) {
            String buchung = eingabe.next();
            int reihe = buchung.charAt(0) - 'A';
            int platz = Integer.parseInt(buchung.substring(1)) - 1; // Felder beginnen bei 0
            belegt[reihe][platz] = true;
        }

        // Erst hier zählen: Eine doppelte Buchung setzt denselben Platz nur noch einmal auf true.
        int frei = 0;
        for (int reihe = 0; reihe < belegt.length; reihe++) {
            System.out.print((char) ('A' + reihe));
            for (int platz = 0; platz < belegt[reihe].length; platz++) {
                if (belegt[reihe][platz]) {
                    System.out.print(" X");
                } else {
                    System.out.print(" .");
                    frei++;
                }
            }
            System.out.println();
        }
        System.out.println("Frei: " + frei);
    }
}
