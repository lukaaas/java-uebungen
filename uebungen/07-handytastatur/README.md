# Übung 7: Handytastatur

**Thema:** Zeichen, `switch`, eigene Methode

Auf alten Handys gehören zu jeder Zifferntaste mehrere Buchstaben. Firmen werben deshalb mit Nummern wie `0800-PIZZA`, die man sich leicht merken kann.

| Taste | 2 | 3 | 4 | 5 | 6 | 7 | 8 | 9 |
|---|---|---|---|---|---|---|---|---|
| Buchstaben | ABC | DEF | GHI | JKL | MNO | PQRS | TUV | WXYZ |

Schreibe ein Programm `Handytastatur`. Es liest eine Zeile ein und ersetzt jeden Buchstaben durch die passende Ziffer. Ob er groß oder klein geschrieben ist, spielt keine Rolle. Alle anderen Zeichen bleiben, wie sie sind.

## Beispiele

| Eingabe | Ausgabe |
|---|---|
| `0800-PIZZA` | `0800-74992` |
| `Ruf Java an` | `783 5282 26` |

## Tipps

- `next()` hört beim ersten Leerzeichen auf, `nextLine()` liest die ganze Zeile.
- `text.charAt(i)` holt ein einzelnes Zeichen aus dem Text.
- Ein `switch` mit Pfeilen erspart dir viele `if`-Abfragen: `case 'A', 'B', 'C' -> '2';`

[Zur Lösung](loesung/Handytastatur.java)
