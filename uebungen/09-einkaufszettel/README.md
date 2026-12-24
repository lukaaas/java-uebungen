# Übung 9: Einkaufszettel

**Thema:** `Map`, zusammenfassen und sortieren

In einer WG schreiben alle auf denselben Einkaufszettel, was fehlt. Manches steht deshalb mehrmals darauf.

Schreibe ein Programm `Einkaufszettel`. Es liest die Anzahl der Einträge ein und danach jeden Eintrag als Menge und Produkt, zum Beispiel `2 Milch`.

Fasse gleiche Produkte zusammen und gib sie alphabetisch sortiert aus. In die letzte Zeile kommt, wie viele verschiedene Produkte es sind.

## Beispiel

Eingabe:

```
4
2 Milch
1 Brot
6 Eier
3 Milch
```

Ausgabe:

```
1 x Brot
6 x Eier
5 x Milch
Produkte: 3
```

## Tipps

- Eine `Map<String, Integer>` merkt sich zu jedem Produkt die Menge.
- `zettel.getOrDefault(produkt, 0)` liefert 0, solange das Produkt noch nicht vorkommt.
- Eine `TreeMap` sortiert ihre Einträge von selbst, eine `HashMap` nicht.

[Zur Lösung](loesung/Einkaufszettel.java)
