# TDT4100 Javaeksamen v2026 - eksamen 1

* Eksamen består av 5 deler.
* Kvar del utgjer *omtrent* 20 % av den totale eksamenskarakteren.
* Les NØYE gjennom dette dokumentet, README for kvar oppgåve og JavaDoc i koden som følgjer med.

## Kontekst

Mars ventar. Der oppe. Det er liksom planen å få opp nokre folk. Og hus. Eller modular, då, som det heiter på fagspråket. Og dette må planleggjast. Så det skal de lage i dag.

Men vent - det er noko meir. Mars er ein *farleg* plass. **Kriiise**! Ein kan miste oksygen, det er jo ikkje heilt bra. Ein kan også bli litt... einsam. Båe desse tinga vil kunne påverke modulane og folka i dei. Vel, det siste påverkar berre folka, då.

Ein siste ting... det er jo litt kjipt viss folk og modular berre skadast, men ingenting kan reparere ting. Derfor er det lagt til, som ein bonus heilt på slutten!

## Deler

Eksamen består av fem deler. Del 2-5 heng saman som eitt prosjekt. Kvar av desse kan påreknast å tilsvara **omtrent** 20% av den fulle eksamen. Vi forbeheld oss retten til å gjera litt justeringar her.

* [Del 1](src/main/java/com/marscolony/part1/README.md) (~20%) - Ti oppgåver som testar litt ulike delar av pensum. Hugs, tenk, les, main, test... løys.
* [Del 2](src/main/java/com/marscolony/part2/README.md) (~20%) - Colonist. Module. HabitatManager. Namn som ikkje treng presentasjon. Gjer klar getterne dine!
* [Del 3](src/main/java/com/marscolony/part3/README.md) (~20%) - Her handlar det om det kjipe - å registrere ulike typar kriser som kan oppstå.
* [Del 4](src/main/java/com/marscolony/part4/README.md) (~20%) - Ok - gjer deg klar til å lesa inn og lage alle desse tinga frå del 2 og 3.
* [Del 5](src/main/java/com/marscolony/part5/README.md) (~20%) - Nokre menneske er gude lytterar, medan andre likar å delegera. Sånn er det med klassane her også.

## Viktige merknader

1. Koden for alle delane ligg i [`src/main/java/com/marscolony/`](src/main/java/com/marscolony/).

2. IKKJE MODIFISER KODEN i [`src/main/java/no/ntnu/tdt4100/`](src/main/java/no/ntnu/tdt4100/). Her vil du finna klassar og anna snacks som kan, eller må, brukast undervegs.

3. Del 2-5 har ei Main.java-klasse som viser ei grunnleggjande bruk av delens klassar. Her isolerast det ikkje noko - alle klassar som testast er dine. Feil eller ikkje.

4. Hugs at du har tilgang til [Javadokumentasjonen](https://eksamensvedlegg.it.ntnu.no/Felles/jdk-21.0.2_doc-all/api/index.html).

5. Du vil finna ein del testar i [`/src/test/java/no/ntnu/tdt4100/marscolony/`](./src/test/java/no/ntnu/tdt4100/marscolony/).

## Testane

* Målet er at dei fungerer uavhengig av uferdige klassar andre stader. Dette er altså einingstestar som lèt som om verda utanfor finst.
* Del 1, 2 og 3 har få testar, medan del 4 og 5 har mange.
* Aldri forvent at testane dekkjer alle krav. Javadoc dekkjer krava.
* Vi har freista å laga testane så dei testar alle måtar du kan implementera ting på, men vi garanterer ikkje at alle testar klarar å dekkja *alle* måtar ting kan implementerast. Dette gjeld først og fremst del 4. Dette er ikkje ein test-dreve eksamen.

## Køyre testane

* Du kan opna ein testklasse og køyre testen med den grøne avspelingsknappen på venstre side av testen. Pila (eller det raude symbolet for at testen 'feilar') ved linja for klassedefinisjonen køyrer *alle* testane i klassen. Du kan også køyre ein spesifikk testmetode ved å klikka på denne.
* Du kan også leggja til eit 'breakpoint' i testklassen eller andre klassar som blir brukte, og debugge testen. Dette gjer det mogleg å trinnvis gå gjennom koden. Du vel debug ved å høgreklikka på symbolet til venstre for linja ved metodestart. Hugs at dette også kan gjerast i `Main`-klassen!
* Alle testar er raude ved eksamenstart.

## Oppgåva di

* Alle klassar skal fyllast inn ved å definera klassefelt og ferdigstilla dei tomme metodane som finst i skjelettet.
* I oppgåver der unntak skal utløysast treng du ikkje bruka tid på å spesifisera ei melding.
* Viss du ikkje skulle klara å implementera ein metode i éin klasse kan du sjølvsagt bruka denne vidare som om den virka. Merk at metoden bør framleis kompilera, alle metodar kompilerer ved hjelp av *dummy* returverdiar, som er verdiar av rett type, men ikkje korrekte. Metodar med feil vil ikkje vera synlege som moglege metodar å bruka i VS Code, og dermed gje rød strek. Dette vil kunna gje litt poengtrekk.
* Feil i koden din, som NullPointerException er ikkje kompileringsproblem (men vil sjølvsagt ikkje gje full poengsum). Dei bør testa eigen kode slik at dei veit at denne køyrer. Bruk Main-klassane og testane, bygg desse ut viss du ønskjer.
* Viss det er nokon forskjellar i dokumentasjon, så skal du følgja denne rekkjefylgja:
  * Javadoc > README-beskriving > testar
