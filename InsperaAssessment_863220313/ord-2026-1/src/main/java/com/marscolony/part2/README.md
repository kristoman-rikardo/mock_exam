# Del 2: Kolonigrunnlag

## Oversikt

Denne delen etablerer den grunnleggende kolonistrukturen: *kolonister* som bor i habitat-*moduler* som forvaltes gjennom en sentral *habitat manager*.

## Klasser som skal implementeres

1. **[`Colonist`](Colonist.java)** - Representerer en person som bor i kolonien, med id, navn, spesialitet og sanity
2. **[`Module`](Module.java)** - Representerer en habitatmodul med oksygennivå og tildelte kolonister
3. **[`HabitatManager`](HabitatManager.java)** - Forvalter en samling moduler og deres kolonister

Merk: Innkapsling er viktig overalt, men vi vil kun håndheve det (og be om det) i del 2. I del 2 skal *alle* returverdier beskyttes med en form for defensiv kopi der det er aktuelt. Ikke eksponer klassefeltene dine.

## Gitte klasser (må ikke endres)

Pakken `no.ntnu.tdt4100` tilbyr alle nødvendige grensesnitt og ekstraklasser. Dette er referanseimplementasjoner levert av kurset og må ikke endres.

| Interface | Formål |
|-------------|--------|
| [`IColonist`](../../../no/ntnu/tdt4100/IColonist.java) | Kolonistgrensesnitt med grunnleggende egenskaper og sanity-håndtering |
| [`IModule`](../../../no/ntnu/tdt4100/IModule.java) | Modulgrensesnitt for habitat-enheter |
| [`IHabitatManager`](../../../no/ntnu/tdt4100/IHabitatManager.java) | Administratorgrensesnitt for moduler og kolonister |
| [`Specialty`](../../../no/ntnu/tdt4100/Specialty.java) | Kolonistyrker (ENGINEER, DOCTOR, BOTANIST, PILOT) |
| En eller annen [`validator`](../../../no/ntnu/tdt4100/ValidationUtils.java)... | Hmm, kan være nyttig |

## Hvordan de fungerer sammen

**Colonist** representerer individer med personlige egenskaper og sanity-tilstand (som kan endres innenfor visse grenser).

**Module** representerer et habitat som inneholder et sett kolonister, og holder oversikt over sitt oksygennivå.

**HabitatManager** er den sentrale koordinatoren:

- Holder oversikt over alle moduler i kolonien
- Håndterer ulike modul- og kolonist-tildelinger
- Tilbyr spørringer om modulene og kolonistene i dem

Hierarkiet: `HabitatManager` forvalter flere `Module`-objekter, som hver inneholder flere `Colonist`-objekter.

![klassediagram](class-diagram-part2.png)

## Eksempel på bruk

Se [`Main.java`](Main.java) for eksempler på å opprette kolonister, moduler og håndtere tildelinger.

**Merk:**
- Du oppfordres til å legge til i denne filen så mye du vil for egen testing og eksperimentering.
- Denne filen bruker ikke mock- eller stub-objekter; den kjører faktisk implementasjonskoden din, som også testes i andre mapper der det er aktuelt.
- I del 2 medfører dette ingen problemer, men vær oppmerksom senere.

## Sammenheng med andre deler

- **Del 3**: Kriser forvaltet av [`CrisisRegistry`](../part3/README.md) påvirker kolonister (via [`IColonist`](../../../no/ntnu/tdt4100/IColonist.java)) og oksygennivåer i moduler.
- **Del 4**: Datafiler lest av [`ColonyDataReader`](../part4/README.md) fyller kolonistrukturen (moduler og kolonister).
- **Del 5**: [`ColonyMonitor`](../part5/README.md) overvåker kolonihendelser og varsler ved hjelp av habitat-manageren og hendelseslyttere.
