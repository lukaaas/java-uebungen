# Übung 14: Altersabfrage

**Thema:** Ausnahmen abfangen

Beim Tippen passieren Fehler. Ein gutes Programm stürzt dann nicht ab, sondern fragt noch einmal.

Schreibe ein Programm `Altersabfrage`. Es liest Zeile für Zeile, bis ein gültiges Alter kommt, also eine ganze Zahl von 0 bis 120. Leerzeichen am Rand sollen nicht stören.

- Ist die Zeile keine ganze Zahl, gib `Keine Zahl:` und die Eingabe aus.
- Passt die Zahl nicht in den Bereich, gib `Nicht zwischen 0 und 120:` und die Zahl aus.
- Bei einem gültigen Alter gib `Alter:` und die Zahl aus. Danach ist das Programm fertig.

Ist die Eingabe zu Ende und kein gültiges Alter dabei, gib `Abgebrochen` aus.

## Beispiel

| Eingabe | Ausgabe |
|---|---|
| `abc` `-5` `34` | `Keine Zahl: abc`<br>`Nicht zwischen 0 und 120: -5`<br>`Alter: 34` |

## Tipps

- `Integer.parseInt("abc")` wirft eine `NumberFormatException`. Mit `try` und `catch` fängst du sie ab.
- Fange nur diese eine Ausnahme ab. Mit `catch (Exception e)` würdest du auch Fehler verstecken, die du sehen willst.
- `eingabe.hasNextLine()` sagt dir, ob noch eine Zeile kommt.

[Zur Lösung](loesung/Altersabfrage.java)
