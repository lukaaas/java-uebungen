# Übung 15: Treppe

**Thema:** Rekursion

Du gehst eine Treppe hoch und nimmst mit jedem Schritt eine, zwei oder drei Stufen. Auf wie viele Arten kommst du oben an?

Bei drei Stufen sind es vier: `1+1+1`, `1+2`, `2+1` und `3`.

Schreibe ein Programm `Treppe`. Es liest die Anzahl der Stufen ein (1 bis 70) und gibt die Zahl der Möglichkeiten aus. Löse die Aufgabe mit einer Methode, die sich selbst aufruft.

## Beispiele

| Eingabe | Ausgabe |
|---|---|
| `3` | `4` |
| `10` | `274` |

## Tipps

- Überlege vom Ende her: Vor dem letzten Schritt standest du eine, zwei oder drei Stufen unter dem Ziel. Wie viele Arten gibt es, bis dorthin zu kommen?
- Eine Rekursion braucht ein Ende. Für null Stufen gibt es genau eine Möglichkeit: stehen bleiben.
- Bei vielen Stufen rechnet das einfache Programm ewig, weil es dieselben Treppen immer wieder durchgeht. Merke dir fertige Ergebnisse in einem Feld.
- Große Ergebnisse passen nicht in ein `int`. Nimm `long`.

[Zur Lösung](loesung/Treppe.java)
