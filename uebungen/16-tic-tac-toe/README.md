# Übung 16: Tic-Tac-Toe

**Thema:** Zweidimensionale Felder, Methoden, alles zusammen

Schreibe einen Schiedsrichter für Tic-Tac-Toe. Die Felder sind so nummeriert:

```
1 2 3
4 5 6
7 8 9
```

Schreibe ein Programm `TicTacToe`. Es liest die Anzahl der Züge ein und danach die Nummern der Felder. X fängt an, dann wechseln sich X und O ab.

- Ist ein Feld schon belegt, gib zum Beispiel `Feld 5 ist belegt` aus. Dann ist dieselbe Seite noch einmal dran.
- Sobald eine Seite drei in einer Reihe hat (waagerecht, senkrecht oder schräg), ist das Spiel vorbei. Weitere Züge zählen nicht mehr.

Gib am Ende das Spielfeld aus, freie Felder als `.`, und darunter das Ergebnis: `X gewinnt`, `O gewinnt`, `Unentschieden` oder `Noch nicht fertig`.

## Beispiel

Eingabe: `6` `1` `5` `2` `5` `9` `3`

Ausgabe:

```
Feld 5 ist belegt
X X X
. O .
. . O
X gewinnt
```

## Tipps

- Aus der Nummer werden Zeile und Spalte: `(feld - 1) / 3` und `(feld - 1) % 3`.
- Schreibe eine Methode `hatGewonnen`, die nur diese eine Frage beantwortet. Es gibt acht Reihen: drei waagerechte, drei senkrechte und zwei schräge.
- Prüfe nach jedem Zug erst auf Sieg und dann auf Unentschieden. Auch der neunte Zug kann noch gewinnen.

[Zur Lösung](loesung/TicTacToe.java)
