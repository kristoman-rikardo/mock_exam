 TDT4100 Javaeksamen v2026 - eksamen 1

* Eksamen består av 5 deler.
* Hver del utgjør *omtrent* 20 % av den totale eksamenskarakteren.
* Les NØYE gjennom dette dokumentet, README for hver oppgave og JavaDoc i koden som følger med.

## Kontekst

Mars venter. Der oppe. Det er liksom planen å få opp noen folk. Og hus. Eller moduler, da, som det heter på fagspråket. Og dette må planlegges. Så det skal dere lage i dag.

Men vent - det er noe mer. Mars er en *farlig* plass. **Kriiise**! Man kan miste oksygen, det er jo ikke helt bra. Man kan også bli litt... ensom. Begge disse tingene vil kunne påvirke modulene og folka i dem. Vel, det siste påvirker bare folka, da.

En siste ting... det er jo litt kjipt hvis folk og moduler bare skades, men ikke noe kan reparere ting. Derfor er det lagt til, som en bonus helt på slutten!

## Deler

Eksamen består av fem deler. Del 2-5 henger sammen som ett prosjekt. Hver av disse kan påregnes å tilsvare **omtrent** 20% av den fulle eksamen. Vi forbeholder oss retten til å gjøre litt justeringer her.

* [Del 1](src/main/java/com/marscolony/part1/README.md) (~20%) - Ti oppgaver som tester litt ulike deler av pensum. Husk, tenk, les, main, test... løs.
* [Del 2](src/main/java/com/marscolony/part2/README.md) (~20%) - Colonist. Module. HabitatManager. Navn som ikke trenger presentasjon. Gjør klar getterne dine!
* [Del 3](src/main/java/com/marscolony/part3/README.md) (~20%) - Her handler det om det kjipe - å registrere ulike typer kriser som kan oppstå.
* [Del 4](src/main/java/com/marscolony/part4/README.md) (~20%) - Ok - gjør deg klar til å lese inn og lage alle disse tingene fra del 2 og 3.
* [Del 5](src/main/java/com/marscolony/part5/README.md) (~20%) - Noen mennesker er gode lyttere, mens andre liker å delegere. Sånn er det med klassene her også.

## Viktige merknader

1. Koden for alle delene ligger i [`src/main/java/com/marscolony/`](src/main/java/com/marscolony/).

2. IKKE MODIFISER KODEN i [`src/main/java/no/ntnu/tdt4100/`](src/main/java/no/ntnu/tdt4100/). Her vil du finne klasser og annet snacks som kan, eller må, brukes undeveis.

3. Del 2-5 har en Main.java-klasse som viser en grunnleggende bruk av delens klasser. Her isoleres det ikkeno - alle klasser som testes er dine. Feil eller ikke.

4. Husk at du har tilgang til [Javadokumentasjonen](https://eksamensvedlegg.it.ntnu.no/Felles/jdk-21.0.2_doc-all/api/index.html).

5. Du vil finne en del tester i [`/src/test/java/no/ntnu/tdt4100/marscolony/`](./src/test/java/no/ntnu/tdt4100/marscolony/).
  
## Testene

* Målet er at de fungerer uavhengig av uferdige klasser andre steder. Dette er altså enhetstester som later som om verden utenfor finnes.
* Del 1, 2 og 3 har få tester, mens del 4 og 5 har mange.
* Aldri forvent at testene dekker alle krav. Javadoc dekker kravene.
* Vi har forsøkt å lage testene så de tester alle måter du kan implementere ting, men vi garanterer ikke at alle tester klarer å dekke *alle* måter ting kan implementeres. Dette gjelder først og fremst del 4. Dette er ikke en test-drevet eksamen.

## Kjøre testene

* Du kan åpne en testklasse og kjøre testen med den grønne avspillingsknappen på venstre side av testen. Pilen (eller det røde symbolet for at testen 'feiler') ved linjen for klassedefinisjonen kjører *alle* testene i klassen. Du kan også kjøre en spesifikk testmetode ved å klikke på denne.
* Du kan også legge til et ‘breakpoint’ i testklassen eller andre klasser som blir brukt, og debugge testen. Dette gjør det mulig å trinnvis gå gjennom koden. Du velger debug ved å høyreklikke på symbolet til venstre for linjen ved metodestart. Husk at dette også kan gjøres i `Main`-klassen!
* Alle tester er røde ved eksamensstart.

## Din oppgave

* Alle klasser skal fylles inn ved å definere klassefelt og ferdigstille de tomme metodene som finnes i skjelettet.
* I oppgaver hvor unntak skal utløses trenger du ikke bruker tid på spesifisere en melding.
* Hvis du ikke skulle klare å implementere en metode i én klasse kan du selvfølgelig bruke denne videre som om den virket. Merk at metoden bør fortsatt kompilere, alle metoder kompilerer ved hjelp av *dummy* return verdier, som er verdier av riktig type, men ikke korrekte. Metoder med feil vil ikke være synlige som mulige metoder å bruke i VS Code, og dermed gi rød strek. Dette vil kunne gi litt poengtrekk.
* Feil i koden din, som NullPointerException er ikke kompileringsproblemer (men vil selvfølgelig ikke gi full poengsum). Dere bør teste deres egen kode slik at dere vet at denne kjører. Bruk Main-klassen og testene, bygg disse ut hvis du ønsker.
* Hvis det er noen forskjeller i dokumentasjon, så skal du følge denne rekkefølgen:
  * Javadoc > README-beskrivelse > tester
