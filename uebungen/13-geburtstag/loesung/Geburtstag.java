import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class Geburtstag {

    static final DateTimeFormatter DATUM = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    public static void main(String[] args) {
        Scanner eingabe = new Scanner(System.in);
        LocalDate heute = LocalDate.parse(eingabe.next(), DATUM);
        LocalDate geburt = LocalDate.parse(eingabe.next(), DATUM);

        int alter = heute.getYear() - geburt.getYear();
        if (geburt.plusYears(alter).isBefore(heute)) {
            alter++; // dieses Jahr war der Geburtstag schon
        }
        // Immer vom Geburtsdatum aus rechnen, sonst geht der 29. Februar verloren.
        long tage = ChronoUnit.DAYS.between(heute, geburt.plusYears(alter));

        if (tage == 0) {
            System.out.println("Alles Gute zum " + alter + ". Geburtstag!");
        } else {
            String einheit = tage == 1 ? " Tag" : " Tage";
            System.out.println("Noch " + tage + einheit + " bis zum " + alter + ". Geburtstag");
        }
    }
}
