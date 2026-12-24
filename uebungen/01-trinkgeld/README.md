# Übung 1: Trinkgeld teilen

**Thema:** Eingabe, Rechnen, Runden

Ihr wart zusammen essen und wollt die Rechnung gleichmäßig teilen.

Schreibe ein Programm `Trinkgeld`, das drei Werte einliest:

1. den Rechnungsbetrag in Euro, zum Beispiel `47,80`
2. das Trinkgeld in ganzen Prozent
3. die Anzahl der Personen

Das Programm gibt aus, wie viel jede Person zahlt. Runde dabei immer auf den nächsten Cent **auf**, damit das Geld sicher reicht.

## Beispiel

| Eingabe | Ausgabe |
|---|---|
| `47,80` `10` `4` | `Jede Person zahlt 13,15 Euro.` |

## Tipps

- Mit `new Scanner(System.in).useLocale(Locale.GERMANY)` versteht der Scanner das Komma.
- Was passiert, wenn du mit `double` rechnest und dann aufrundest? Probiere `7,00` Euro, `10` Prozent und `1` Person. Heraus kommen müssen `7,70` Euro.

[Zur Lösung](loesung/Trinkgeld.java)
