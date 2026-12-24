# Java-Übungen für den Einstieg

Kleine Aufgaben aus dem Alltag, mit denen du die Grundlagen von Java übst. Zu jeder Übung gibt es Tipps, eine erklärte Lösung und Beispiele, mit denen du dein Programm automatisch prüfen kannst.

## Übungen

| Nr. | Übung | Thema |
|---|---|---|
| 1 | [Trinkgeld teilen](uebungen/01-trinkgeld) | Eingabe, Rechnen, Runden |
| 2 | [Passwort prüfen](uebungen/02-passwort) | Zeichenketten, Schleifen, Bedingungen |
| 3 | [Wie lang ist die Playlist?](uebungen/03-playlist) | Felder, Schleifen, Zeiten umrechnen |
| 4 | [Parkautomat](uebungen/04-parkautomat) | Methoden, ganzzahlig rechnen, Felder |
| 5 | [Sparziel](uebungen/05-sparziel) | `while`-Schleife, Bedingungen |
| 6 | [Kinosaal](uebungen/06-kinosaal) | Verschachtelte Schleifen, zweidimensionale Felder |
| 7 | [Handytastatur](uebungen/07-handytastatur) | Zeichen, `switch`, eigene Methode |
| 8 | [Vokabeltest](uebungen/08-vokabeltest) | Zeichenketten zerlegen und vergleichen |
| 9 | [Einkaufszettel](uebungen/09-einkaufszettel) | `Map`, zusammenfassen und sortieren |
| 10 | [Kaffeemaschine](uebungen/10-kaffeemaschine) | Klassen und Objekte |
| 11 | [Fahrzeugverleih](uebungen/11-fahrzeugverleih) | Vererbung, abstrakte Klassen |
| 12 | [Bestenliste](uebungen/12-bestenliste) | Records, Listen sortieren |
| 13 | [Geburtstag](uebungen/13-geburtstag) | Mit Datum rechnen |
| 14 | [Altersabfrage](uebungen/14-altersabfrage) | Ausnahmen abfangen |
| 15 | [Treppe](uebungen/15-treppe) | Rekursion |
| 16 | [Tic-Tac-Toe](uebungen/16-tic-tac-toe) | Zweidimensionale Felder, Methoden, alles zusammen |

## So übst du

Du brauchst Java 17 oder neuer. Ob es installiert ist, zeigt dir `java --version`.

1. Lade das Projekt herunter und öffne den Ordner in einem Terminal.
2. Lies die Aufgabe und schreibe deine Lösung, zum Beispiel in `Trinkgeld.java` im Hauptordner.
3. Prüfe sie:

   ```
   java Pruefen.java 1 Trinkgeld.java
   ```

Das Programm startet deine Lösung mit mehreren Eingaben und zeigt dir, wo die Ausgabe abweicht:

```
01-trinkgeld (Trinkgeld.java)
  ok      1-beispiel
  FALSCH  2-genau
    Eingabe:  7,00 | 10 | 1
    Erwartet: Jede Person zahlt 7,70 Euro.
    Bekommen: Jede Person zahlt 7,71 Euro.
  ok      3-ohne-trinkgeld

Noch nicht richtig: 1
```

Ohne Angaben prüft `java Pruefen.java` alle Musterlösungen.

## Aufbau

Jede Übung hat einen eigenen Ordner in `uebungen`:

- `README.md` mit Aufgabe, Beispielen und Tipps
- `loesung` mit der Musterlösung
- `tests` mit Eingaben (`.ein.txt`) und den erwarteten Ausgaben (`.aus.txt`)
