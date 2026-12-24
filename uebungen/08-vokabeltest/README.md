# Übung 8: Vokabeltest

**Thema:** Zeichenketten zerlegen und vergleichen

Schreibe ein Programm `Vokabeltest`, das einen Vokabeltest auswertet. Es liest zuerst die Anzahl der Wörter ein. Danach folgt für jedes Wort eine Zeile mit drei Teilen, getrennt durch Strichpunkte: das deutsche Wort, die richtige Übersetzung und die Antwort.

Groß- und Kleinschreibung und Leerzeichen am Rand der Antwort sind egal. Wer nichts hinschreibt, hat falsch geantwortet.

Gib für jede falsche Antwort die richtige Lösung aus und zum Schluss, wie viele Antworten gestimmt haben.

## Beispiel

Eingabe:

```
3
Hund;dog;Dog
Haus;house;hose
Katze;cat;
```

Ausgabe:

```
Haus = house
Katze = cat
1 von 3 richtig
```

## Tipps

- Nach `nextInt()` steht das Zeilenende noch in der Eingabe, und das nächste `nextLine()` liefert dann eine leere Zeile. Lies die Anzahl deshalb mit `Integer.parseInt(eingabe.nextLine())`.
- `zeile.split(";")` lässt leere Teile am Ende weg. Mit `zeile.split(";", -1)` bleiben sie erhalten.
- Vergleiche Texte mit `equals` oder `equalsIgnoreCase`, nie mit `==`.

[Zur Lösung](loesung/Vokabeltest.java)
