# Übung 10: Kaffeemaschine

**Thema:** Klassen und Objekte

In eine Kaffeemaschine passen 1000 ml Wasser und 100 g Bohnen. Am Anfang ist beides voll. Jedes Getränk braucht etwas anderes:

| Getränk | Wasser | Bohnen |
|---|---|---|
| Espresso | 40 ml | 8 g |
| Kaffee | 200 ml | 12 g |

Schreibe eine Klasse `Kaffeemaschine`, die sich ihren Vorrat merkt, und ein Programm `Kaffeepause`, das sie benutzt. Beide dürfen in derselben Datei stehen, `Kaffeepause` zuerst.

Das Programm liest Befehle ein, bis `ende` kommt:

- `espresso` und `kaffee` geben `Espresso fertig` oder `Kaffee fertig` aus. Reicht der Vorrat nicht, kommt stattdessen `Wasser fehlt` oder `Bohnen fehlen`, und nichts wird verbraucht. Fehlt beides, melde nur das Wasser.
- `wasser` und `bohnen` füllen den Vorrat wieder ganz auf und geben nichts aus.
- `ende` gibt den Rest aus und beendet das Programm.

## Beispiel

| Eingabe | Ausgabe |
|---|---|
| `espresso` `kaffee` `ende` | `Espresso fertig`<br>`Kaffee fertig`<br>`Rest: 760 ml Wasser, 80 g Bohnen` |

## Tipps

- Mache die Attribute `private`. Dann kann nur die Maschine selbst ihren Vorrat ändern.
- Espresso und Kaffee unterscheiden sich nur in den Mengen. Eine Methode mit Parametern reicht für beide.
- Prüfe erst, ob alles reicht, und ziehe danach ab.

[Zur Lösung](loesung/Kaffeepause.java)
