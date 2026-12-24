# Übung 12: Bestenliste

**Thema:** Records, Listen sortieren

Nach einem Spieleabend soll eine Bestenliste an die Wand.

Schreibe ein Programm `Bestenliste`. Es liest die Anzahl der Personen ein und danach für jede Person den Namen und die Punkte, zum Beispiel `Mia 320`.

Sortiere nach Punkten, die meisten zuerst. Haben mehrere gleich viele Punkte, kommen sie in alphabetischer Reihenfolge und teilen sich den Platz. Dahinter geht es weiter wie beim Sport: Nach zwei zweiten Plätzen kommt der vierte.

## Beispiel

Eingabe:

```
4
Mia 320
Jan 410
Ole 320
Eva 150
```

Ausgabe:

```
1. Jan 410
2. Mia 320
2. Ole 320
4. Eva 150
```

## Tipps

- Mit `record Eintrag(String name, int punkte) { }` bekommst du eine fertige kleine Klasse für Name und Punkte.
- `Comparator.comparingInt(Eintrag::punkte)` sortiert aufsteigend, mit `.reversed()` dahinter absteigend. Mit `.thenComparing(...)` legst du fest, was bei Gleichstand gilt.
- Vergleiche beim Ausgeben mit der Person davor. Nur bei weniger Punkten beginnt ein neuer Platz.

[Zur Lösung](loesung/Bestenliste.java)
