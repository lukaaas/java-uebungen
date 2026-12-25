# Übung 17: Geheimschrift

**Thema:** Mit Zeichen rechnen, Rest mit `%`

Schon Julius Cäsar soll seine Briefe verschlüsselt haben. Er schob jeden Buchstaben im Alphabet um drei Stellen weiter: Aus A wird D, aus B wird E, und aus Z wird wieder C.

Schreibe ein Programm `Geheimschrift`. Es liest zuerst ein, um wie viele Stellen verschoben wird, und danach eine Zeile Text. Gib den verschlüsselten Text aus.

Große Buchstaben bleiben groß, kleine bleiben klein. Ziffern, Leerzeichen und Satzzeichen ändern sich nicht. Umlaute kommen nicht vor.

Mit einer negativen Zahl geht es rückwärts. So wird der Text wieder lesbar.

## Beispiele

Eingabe:

```
3
Treffen um 8 am Kino!
```

Ausgabe:

```
Wuhiihq xp 8 dp Nlqr!
```

Mit `-3` und dem verschlüsselten Text kommt wieder `Treffen um 8 am Kino!` heraus.

## Tipps

- Nach `nextInt()` steht das Zeilenende noch in der Eingabe. Lies die Zahl deshalb mit `Integer.parseInt(eingabe.nextLine())`.
- Mit Zeichen kannst du rechnen: `zeichen - 'a'` ergibt bei a die 0, bei b die 1 und bei z die 25. Zurück geht es mit `(char) ('a' + stelle)`.
- Mit `% 26` fängst du hinter dem Z wieder vorne an. Bei negativen Zahlen kommt dabei aber etwas Negatives heraus: `-1 % 26` ist `-1`. `Math.floorMod(-1, 26)` ergibt dagegen 25.

Für echte Geheimnisse taugt das Verfahren nicht. Es gibt nur 25 Möglichkeiten, und die sind schnell durchprobiert.

[Zur Lösung](loesung/Geheimschrift.java)
