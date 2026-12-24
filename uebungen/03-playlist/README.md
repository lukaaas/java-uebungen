# Übung 3: Wie lang ist die Playlist?

**Thema:** Felder, Schleifen, Zeiten umrechnen

Schreibe ein Programm `Playlist`. Es liest zuerst die Anzahl der Songs ein und danach die Länge jedes Songs als `Minuten:Sekunden`, zum Beispiel `3:07`.

Gib zwei Zeilen aus:

1. die gesamte Länge als `Stunden:Minuten:Sekunden`
2. den längsten Song mit seiner Nummer. Sind mehrere gleich lang, zählt der erste.

Minuten und Sekunden haben in der ersten Zeile immer zwei Stellen, in der zweiten nur die Sekunden.

## Beispiel

| Eingabe | Ausgabe |
|---|---|
| `3` `3:07` `5:12` `4:41` | `Gesamt: 0:13:00`<br>`Rekord: Song 2 mit 5:12` |

## Tipps

- `"3:07".split(":")` macht daraus ein Feld mit `"3"` und `"07"`.
- Rechne zuerst alles in Sekunden um und erst bei der Ausgabe wieder zurück.
- `%02d` füllt in `printf` mit einer Null auf.

[Zur Lösung](loesung/Playlist.java)
