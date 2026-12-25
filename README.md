# Java-Übungen für den Einstieg

Kleine Aufgaben aus dem Alltag, mit denen du die Grundlagen von Java übst. Zu jeder Übung gibt es Tipps, eine erklärte Lösung und Beispiele, mit denen du dein Programm automatisch prüfen kannst.

## Übungen

Du fängst gerade erst mit Java an? Beginne mit 1, 2, 5 und 7. Danach kannst du dir aussuchen, was dich interessiert.

| Nr. | Übung | Thema | Stufe |
|---|---|---|---|
| 1 | [Trinkgeld teilen](uebungen/01-trinkgeld) | Eingabe, Rechnen, Runden | leicht |
| 2 | [Passwort prüfen](uebungen/02-passwort) | Zeichenketten, Schleifen, Bedingungen | leicht |
| 3 | [Wie lang ist die Playlist?](uebungen/03-playlist) | Felder, Schleifen, Zeiten umrechnen | mittel |
| 4 | [Parkautomat](uebungen/04-parkautomat) | Methoden, ganzzahlig rechnen, Felder | mittel |
| 5 | [Sparziel](uebungen/05-sparziel) | `while`-Schleife, Bedingungen | leicht |
| 6 | [Kinosaal](uebungen/06-kinosaal) | Verschachtelte Schleifen, zweidimensionale Felder | mittel |
| 7 | [Handytastatur](uebungen/07-handytastatur) | Zeichen, `switch`, eigene Methode | leicht |
| 8 | [Vokabeltest](uebungen/08-vokabeltest) | Zeichenketten zerlegen und vergleichen | mittel |
| 9 | [Einkaufszettel](uebungen/09-einkaufszettel) | `Map`, zusammenfassen und sortieren | mittel |
| 10 | [Kaffeemaschine](uebungen/10-kaffeemaschine) | Klassen und Objekte | mittel |
| 11 | [Fahrzeugverleih](uebungen/11-fahrzeugverleih) | Vererbung, abstrakte Klassen | schwer |
| 12 | [Bestenliste](uebungen/12-bestenliste) | Records, Listen sortieren | schwer |
| 13 | [Geburtstag](uebungen/13-geburtstag) | Mit Datum rechnen | mittel |
| 14 | [Altersabfrage](uebungen/14-altersabfrage) | Ausnahmen abfangen | mittel |
| 15 | [Treppe](uebungen/15-treppe) | Rekursion | schwer |
| 16 | [Tic-Tac-Toe](uebungen/16-tic-tac-toe) | Zweidimensionale Felder, Methoden, alles zusammen | schwer |
| 17 | [Geheimschrift](uebungen/17-geheimschrift) | Mit Zeichen rechnen, Rest mit `%` | mittel |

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
