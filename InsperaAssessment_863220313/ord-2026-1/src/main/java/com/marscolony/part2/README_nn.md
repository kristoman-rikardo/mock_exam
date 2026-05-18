# Del 2: Kolonigrunnlag

## Oversikt

Denne delen etablerer den grunnleggjande kolonistrukturen: *kolonistar* som bur i habitat-*modular* som blir forvalta gjennom ein sentral *habitat manager*.

## Klassar som skal implementerast

1. **[`Colonist`](Colonist.java)** - Representerer ein person som bur i kolonien, med id, namn, spesialitet og sanity
2. **[`Module`](Module.java)** - Representerer ein habitatmodul med oksygennivå og tildelte kolonistar
3. **[`HabitatManager`](HabitatManager.java)** - Forvaltar ei samling modular og deira kolonistar

Merk: Innkapsling er viktig overalt, men vi vil berre krevje det (og be om det) i del 2. I del 2 skal *alle* returverdiar vernast med ein form for defensiv kopi der det er aktuelt. Ikkje eksponer klassefelta dine.

## Gjevne klassar (må ikkje endrast)

Pakken `no.ntnu.tdt4100` tilbyr alle nødvendige grensesnitt og ekstraklassar. Dette er referanseimplementasjonar levert av kurset og må ikkje endrast.

| Interface | Føremål |
|-------------|---------|
| [`IColonist`](../../../no/ntnu/tdt4100/IColonist.java) | Kolonistgrensesnitt med grunnleggjande eigenskapar og sanity-handtering |
| [`IModule`](../../../no/ntnu/tdt4100/IModule.java) | Modulgrensesnitt for habitat-einingar |
| [`IHabitatManager`](../../../no/ntnu/tdt4100/IHabitatManager.java) | Administratorgrensesnitt for modular og kolonistar |
| [`Specialty`](../../../no/ntnu/tdt4100/Specialty.java) | Kolonistyrker (ENGINEER, DOCTOR, BOTANIST, PILOT) |
| Ei eller anna [`validator`](../../../no/ntnu/tdt4100/ValidationUtils.java)... | Hmm, kan vere nyttig |

## Korleis dei fungerer saman

**Colonist** representerer individ med personlege eigenskapar og sanity-tilstand (som kan endrast innanfor visse grenser).

**Module** representerer eit habitat som inneheld eit sett kolonistar, og held oversikt over sitt oksygennivå.

**HabitatManager** er den sentrale koordinatoren:

- Held oversikt over alle modular i kolonien
- Handterer ulike modul- og kolonist-tildelingar
- Tilbyr spørjingar om modulane og kolonistane i dei

Hierarkiet: `HabitatManager` forvaltar fleire `Module`-objekt, som kvar inneheld fleire `Colonist`-objekt.

![klasse-diagram](class-diagram-part2.png)

## Døme på bruk

Sjå [`Main.java`](Main.java) for døme på å opprette kolonistar, modular og handtere tildelingar.

**Merk:**
- Du vert oppmoda til å leggje til i denne fila så mykje du vil for eigen testing og eksperimentering.
- Denne fila bruker ikkje mock- eller stub-objekt; han køyrer faktisk implementasjonskoden din, som også blir testa i andre mapper der det er aktuelt.
- I del 2 medfører dette ingen problem, men ver oppmerksam seinare.

## Samanheng med andre delar

- **Del 3**: Kriser forvalta av [`CrisisRegistry`](../part3/README_nn.md) påverkar kolonistar (via [`IColonist`](../../../no/ntnu/tdt4100/IColonist.java)) og oksygennivå i modular.
- **Del 4**: datafiler lesne av [`ColonyDataReader`](../part4/README_nn.md) fyller kolonistrukturen (moduler og kolonistar).
- **Del 5**: [`ColonyMonitor`](../part5/README.md) overvaker kolonihendingar og varslar ved hjelp av habitat-manageren og hendingslyttarar.
