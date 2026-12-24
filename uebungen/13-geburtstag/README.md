# Übung 13: Geburtstag

**Thema:** Mit Datum rechnen

Wie lange dauert es noch bis zum nächsten Geburtstag?

Schreibe ein Programm `Geburtstag`. Es liest zuerst das heutige Datum und dann das Geburtsdatum ein, beide in der Form `24.12.2026`.

Gib aus, in wie vielen Tagen der nächste Geburtstag ist und der wievielte es wird. Achte auf die Einzahl bei einem Tag. Ist der Geburtstag heute, gratuliere stattdessen.

Wer am 29. Februar geboren ist, feiert in Jahren ohne diesen Tag am 28. Februar.

## Beispiele

| Eingabe | Ausgabe |
|---|---|
| `24.12.2026` `07.03.1999` | `Noch 73 Tage bis zum 28. Geburtstag` |
| `07.03.2027` `07.03.1999` | `Alles Gute zum 28. Geburtstag!` |

## Tipps

- `LocalDate` steht für ein Datum ohne Uhrzeit. `LocalDate.parse(text, DateTimeFormatter.ofPattern("dd.MM.yyyy"))` macht aus dem Text ein Datum.
- `ChronoUnit.DAYS.between(a, b)` zählt die Tage zwischen zwei Daten. Schaltjahre berücksichtigt Java dabei von selbst.
- `geburt.plusYears(28)` ergibt den 28. Geburtstag, auch für jemanden vom 29. Februar.

[Zur Lösung](loesung/Geburtstag.java)
