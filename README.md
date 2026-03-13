# Advent of Code – Kotlin Solutions

Detta projekt innehåller lösningar på tre uppgifter från **Advent of Code 2020**.  
Syftet med uppgiften var att träna problemlösning och funktionell programmering i **Kotlin**.

Programmet körs som en enkel konsolapplikation och läser input-data från textfiler.

---

## Tekniker

- Kotlin
- Gradle
- IntelliJ IDEA
- File I/O
- Grundläggande algoritmer och datastrukturer

---

## Projektstruktur

Projektet är uppdelat enligt följande:

- **Main.kt** – Applikationens startpunkt och terminalutskrift
- **Day01.kt** – Lösning för Advent of Code Day 1
- **Day02.kt** – Lösning för Advent of Code Day 2
- **Day06.kt** – Lösning för Advent of Code Day 6

Input-data läses från textfiler i `src/main/resources`.

---

## Uppgifter

### Day 1 – Report Repair

Programmet letar efter tal i input-filen som tillsammans ger summan **2020**.

- **Part A** – hittar två tal vars summa är 2020 och returnerar deras produkt.
- **Part B** – hittar tre tal vars summa är 2020 och returnerar deras produkt.

---

### Day 2 – Password Philosophy

Varje rad innehåller en lösenordspolicy och ett lösenord.

- **Part A** – kontrollerar om en bokstav förekommer inom ett visst intervall i lösenordet.
- **Part B** – kontrollerar om bokstaven finns på exakt en av två positioner i lösenordet.

Programmet räknar hur många lösenord som är giltiga.

---

### Day 6 – Custom Customs

Input-data består av grupper av personer och deras svar på frågor (a–z).

- **Part A** – räknar frågor där **någon i gruppen** svarade "yes".
- **Part B** – räknar frågor där **alla i gruppen** svarade "yes".

Resultatet summeras för alla grupper.

---

<h2 align="center">Exekvering av applikationen</h2>

<p align="center">
  <img src="docs/console_output_aoc_kotlin.png" alt="Konsolutskrift från Advent of Code Kotlin-programmet">
  <br>
  <em>Exempel på konsolutskrift när programmet körs och beräknar resultaten.</em>
</p>

---

## Källa

Problemen är hämtade från Advent of Code 2020  
https://adventofcode.com/2020