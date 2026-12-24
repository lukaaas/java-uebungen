import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Prüft Lösungen mit den Beispielen aus den Ordnern "tests".
 *
 * java Pruefen.java                     prüft alle Musterlösungen
 * java Pruefen.java 1                   prüft nur die Musterlösung zu Übung 1
 * java Pruefen.java 1 Trinkgeld.java    prüft deine eigene Datei zu Übung 1
 */
public class Pruefen {

    private static final Path UEBUNGEN = Path.of("uebungen");
    private static final int ZEITLIMIT_SEKUNDEN = 20;

    public static void main(String[] args) throws Exception {
        if (!Files.isDirectory(UEBUNGEN)) {
            abbrechen("Bitte im Hauptordner des Projekts starten (dort, wo Pruefen.java liegt).");
        }

        List<Path> ordner = inhalt(UEBUNGEN, "");
        if (args.length > 0) {
            ordner.removeIf(o -> !passtZurNummer(o, args[0]));
            if (ordner.isEmpty()) {
                abbrechen("Übung " + args[0] + " gibt es nicht.");
            }
        }

        int fehler = 0;
        for (Path uebung : ordner) {
            Path programm = args.length > 1 ? Path.of(args[1]) : inhalt(uebung.resolve("loesung"), ".java").get(0);
            fehler += pruefe(uebung, programm);
        }

        System.out.println();
        System.out.println(fehler == 0 ? "Alles richtig!" : "Noch nicht richtig: " + fehler);
        System.exit(fehler == 0 ? 0 : 1);
    }

    /** Startet das Programm mit jeder Eingabe und vergleicht die Ausgabe. Gibt die Zahl der Fehler zurück. */
    private static int pruefe(Path uebung, Path programm) throws Exception {
        System.out.println(uebung.getFileName() + " (" + programm.getFileName() + ")");
        int fehler = 0;
        for (Path eingabe : inhalt(uebung.resolve("tests"), ".ein.txt")) {
            String name = eingabe.getFileName().toString().replace(".ein.txt", "");
            String erwartet = lies(eingabe.resolveSibling(name + ".aus.txt"));
            String bekommen = starte(programm, eingabe);
            if (erwartet.equals(bekommen)) {
                System.out.println("  ok      " + name);
            } else {
                fehler++;
                System.out.println("  FALSCH  " + name);
                System.out.println("    Eingabe:  " + lies(eingabe).replace("\n", " | "));
                System.out.println("    Erwartet: " + erwartet.replace("\n", " | "));
                System.out.println("    Bekommen: " + bekommen.replace("\n", " | "));
            }
        }
        return fehler;
    }

    private static String starte(Path programm, Path eingabe) throws IOException, InterruptedException {
        Path ausgabe = Files.createTempFile("ausgabe", ".txt");
        try {
            Process prozess = new ProcessBuilder("java", programm.toString())
                    .redirectInput(eingabe.toFile())
                    .redirectOutput(ausgabe.toFile())
                    .redirectError(ProcessBuilder.Redirect.INHERIT)
                    .start();
            if (!prozess.waitFor(ZEITLIMIT_SEKUNDEN, TimeUnit.SECONDS)) {
                prozess.destroyForcibly().waitFor();
                return "(abgebrochen: läuft länger als " + ZEITLIMIT_SEKUNDEN + " Sekunden)";
            }
            return lies(ausgabe);
        } finally {
            Files.deleteIfExists(ausgabe);
        }
    }

    /** Liest eine Datei und gleicht Zeilenenden und Leerzeichen am Rand an. */
    private static String lies(Path datei) throws IOException {
        return new String(Files.readAllBytes(datei), StandardCharsets.UTF_8)
                .lines().map(String::stripTrailing).collect(Collectors.joining("\n")).strip();
    }

    private static List<Path> inhalt(Path ordner, String endung) throws IOException {
        try (Stream<Path> dateien = Files.list(ordner)) {
            return dateien
                    .filter(d -> d.getFileName().toString().endsWith(endung))
                    .filter(d -> !endung.isEmpty() || Files.isDirectory(d))
                    .sorted()
                    .collect(Collectors.toCollection(ArrayList::new));
        }
    }

    private static boolean passtZurNummer(Path ordner, String nummer) {
        String vorne = ordner.getFileName().toString().split("-")[0];
        return nummer.matches("\\d{1,3}") && Integer.parseInt(vorne) == Integer.parseInt(nummer);
    }

    private static void abbrechen(String meldung) {
        System.err.println(meldung);
        System.exit(2);
    }
}
