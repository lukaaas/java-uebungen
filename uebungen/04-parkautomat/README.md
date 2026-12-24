# Übung 4: Parkautomat

**Thema:** Methoden, ganzzahlig rechnen, Felder

Ein Parkhaus hat diese Preise:

- Die ersten 30 Minuten sind kostenlos.
- Danach kostet jede angefangene Stunde 2 Euro, gerechnet ab der ersten Minute.
- Mehr als 15 Euro werden es nie.

Schreibe ein Programm `Parkautomat`. Es liest die Parkdauer in Minuten ein und danach den eingeworfenen Betrag in ganzen Euro.

Gib zuerst den Preis aus und danach das Rückgeld mit möglichst wenigen Münzen und Scheinen. Zur Verfügung stehen 10, 5, 2 und 1 Euro. Reicht das Geld nicht, gib stattdessen aus, wie viel fehlt.

## Beispiele

| Eingabe | Ausgabe |
|---|---|
| `135` `20` | `Preis: 6 Euro`<br>`1 x 10 Euro`<br>`2 x 2 Euro` |
| `61` `3` | `Preis: 4 Euro`<br>`Noch offen: 1 Euro` |

## Tipps

- Schreibe eine eigene Methode `preis(int minuten)`. So kannst du sie einzeln ausprobieren.
- Teste die Grenzen: 30 und 31 Minuten, 60 und 61 Minuten.
- Gib beim Rückgeld immer zuerst das größte passende Stück zurück.

[Zur Lösung](loesung/Parkautomat.java)
