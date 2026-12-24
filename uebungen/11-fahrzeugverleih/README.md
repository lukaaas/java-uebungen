# Übung 11: Fahrzeugverleih

**Thema:** Vererbung, abstrakte Klassen

Ein Laden verleiht drei Arten von Fahrzeugen, und jede wird anders abgerechnet:

| Fahrzeug | Preis |
|---|---|
| `fahrrad` | 1,50 Euro für jede angefangene halbe Stunde |
| `lastenrad` | wie das Fahrrad und einmalig 4 Euro dazu |
| `roller` | 1 Euro zum Start und 19 Cent pro Minute |

Schreibe ein Programm `Fahrzeugverleih`. Es liest die Anzahl der Fahrten ein und danach jede Fahrt als Fahrzeug und Minuten, zum Beispiel `roller 12`. Gib für jede Fahrt den Preis aus und am Ende die Summe.

Löse die Aufgabe mit einer abstrakten Klasse `Fahrzeug` und einer eigenen Klasse für jede Art.

## Beispiel

Eingabe:

```
3
fahrrad 45
roller 12
lastenrad 30
```

Ausgabe:

```
fahrrad: 3,00 Euro
roller: 3,28 Euro
lastenrad: 5,50 Euro
Summe: 11,78 Euro
```

## Tipps

- Rechne in Cent, dann gibt es keine Rundungsfehler. Erst bei der Ausgabe werden daraus Euro.
- Eine Variable vom Typ `Fahrzeug` kann jede der drei Arten aufnehmen. Java ruft von selbst die passende Methode `preis` auf.
- Ein Lastenrad ist ein Fahrrad mit Aufpreis. Mit `super.preis(minuten)` benutzt es die Rechnung des Fahrrads mit.

[Zur Lösung](loesung/Fahrzeugverleih.java)
