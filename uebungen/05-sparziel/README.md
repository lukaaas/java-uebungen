# Übung 5: Sparziel

**Thema:** `while`-Schleife, Bedingungen, Rest beim Teilen

Du sparst auf etwas Größeres und legst jeden Monat den gleichen Betrag zurück. In jedem zwölften Monat legt deine Oma 50 Euro dazu.

Schreibe ein Programm `Sparziel`. Es liest drei ganze Zahlen ein: was du schon hast, was du jeden Monat zurücklegst (mindestens 1 Euro) und was du am Ende haben willst.

Gib aus, nach wie vielen Monaten das Ziel erreicht ist und wie viel du dann hast. Achte auf die Einzahl bei einem Monat. Reicht das Geld schon am Anfang, gib `Das Ziel ist schon erreicht.` aus.

## Beispiele

| Eingabe | Ausgabe |
|---|---|
| `0` `50` `1000` | `Nach 19 Monaten: 1000 Euro` |
| `90` `20` `100` | `Nach 1 Monat: 110 Euro` |

## Tipps

- Du weißt vorher nicht, wie oft sich die Schleife wiederholt. Genau dafür gibt es `while`.
- `monat % 12 == 0` ist in jedem zwölften Monat wahr.
- Ist das Ziel schon am Anfang erreicht, läuft die `while`-Schleife kein einziges Mal.

[Zur Lösung](loesung/Sparziel.java)
