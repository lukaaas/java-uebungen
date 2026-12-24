# Übung 2: Passwort prüfen

**Thema:** Zeichenketten, Schleifen, Bedingungen

Schreibe ein Programm `Passwort`, das ein Passwort einliest und prüft, ob es diese Regeln erfüllt:

- mindestens 10 Zeichen
- mindestens ein Buchstabe von `A` bis `Z`
- mindestens ein Buchstabe von `a` bis `z`
- mindestens eine Ziffer

Gib für jede verletzte Regel eine Zeile aus, in genau dieser Reihenfolge. Ist alles erfüllt, gib `Passwort ist okay.` aus.

## Beispiele

| Eingabe | Ausgabe |
|---|---|
| `Sommerregen24` | `Passwort ist okay.` |
| `hallo` | `Fehlt: mindestens 10 Zeichen`<br>`Fehlt: Buchstabe A-Z`<br>`Fehlt: Ziffer` |

## Tipps

- `passwort.charAt(i)` liefert das Zeichen an der Stelle `i`.
- Zeichen lassen sich vergleichen: `c >= 'a' && c <= 'z'`.
- Merke dir in `boolean`-Variablen, was du schon gefunden hast.

[Zur Lösung](loesung/Passwort.java)
