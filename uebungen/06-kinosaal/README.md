# Übung 6: Kinosaal

**Thema:** Verschachtelte Schleifen, zweidimensionale Felder, Zeichen

Ein Kino will auf einen Blick sehen, welche Plätze noch frei sind. Die Reihen heißen A, B, C und so weiter, die Plätze sind ab 1 nummeriert.

Schreibe ein Programm `Kinosaal`. Es liest die Anzahl der Reihen (höchstens 26), die Plätze pro Reihe und die Anzahl der Buchungen ein. Danach folgt jede Buchung als Reihe und Platz, zum Beispiel `B4`.

Gib den Saal Reihe für Reihe aus, mit `.` für einen freien und `X` für einen belegten Platz. In die letzte Zeile kommt die Zahl der freien Plätze. Wird ein Platz doppelt gebucht, zählt er nur einmal.

## Beispiel

Eingabe: `3` `4` `3` `B4` `C2` `C3`

Ausgabe:

```
A . . . .
B . . . X
C . X X .
Frei: 9
```

## Tipps

- Ein `boolean[][]` merkt sich für jeden Platz, ob er belegt ist.
- `'B' - 'A'` ergibt 1. So wird aus dem Buchstaben eine Stelle im Feld.
- Platznummern können zwei Ziffern haben. `"A10".substring(1)` ergibt `"10"`.
- Die äußere Schleife geht durch die Reihen, die innere durch die Plätze. Der Zeilenumbruch kommt nach der inneren Schleife.

[Zur Lösung](loesung/Kinosaal.java)
