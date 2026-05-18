# Del 3: Krisehåndtering

## Oversikt

Denne delen består av en del A og en del B som er atskilte.

Del A:

- [`CrisisDispatchQueue`](CrisisDispatchQueue.java) er en separat, liten klasse med en problematisk implementasjon. Oppgaven din er å debugge denne. Denne klassen vil ikke bli brukt andre steder.

Del B:

*I rommet kan ting skje med andre ting. I dette tilfellet kan to ulike former for kriser oppstå i en modul. Den ene påvirker bare kolonister i en modul, mens den andre påvirker både selve modulen og kolonistene inni den. Målet ditt er å implementere selve krisesystemet, og registeret som holder oversikt over hvilke kriser som er registrert.*

## Klasser som skal implementeres

1. **[`IsolationEvent`](IsolationEvent.java)** - Isoleringskrise med spesialitetsbaserte effekter for kolonister, utvider [`AbstractCrisis`](../../../no/ntnu/tdt4100/part3/AbstractCrisis.java)
2. **[`OxygenLeak`](OxygenLeak.java)** - Krise som påvirker modulens oksygen pluss spesialitetsbaserte effekter for kolonister, utvider [`AbstractCrisis`](../../../no/ntnu/tdt4100/part3/AbstractCrisis.java)
3. **[`CrisisFactory`](CrisisFactory.java)** - Statisk fabrikk som lager ulike `AbstractCrisis`-objekter basert på strenginndata – kan være nyttig
4. **[`CrisisRegistry`](CrisisRegistry.java)** - Statisk register som holder oversikt over alle aktive kriser på tvers av moduler

## Gitte klasser (må ikke endres)

| Klasse | Formål |
|--------|--------|
| [`AbstractCrisis`](../../../no/ntnu/tdt4100/part3/AbstractCrisis.java) | Baseklasse som bruker Template Method-mønsteret |
| [`ColonyManagementException`](../../../no/ntnu/tdt4100/part3/ColonyManagementException.java) | Sjekket unntak for kriseoperasjoner |

## Hvordan de fungerer sammen

**OxygenLeak** og **IsolationEvent** utvider **AbstractCrisis** og implementerer `getSpecialtyModifiers()` for å definere hvordan ulike kolonistspesialiteter påvirkes. Template Method i `AbstractCrisis` bruker disse modifikatorene til å beregne faktisk sanity-reduksjon når `affectColonist()` kalles.

**CrisisRegistry** er et statisk verktøy som holder oversikt over alle kriser på tvers av alle moduler. Det tilbyr metoder for å registrere, løse og søke etter kriser. At det er statisk betyr at det er globalt tilgjengelig og opprettholder tilstand for hele kolonien. Det tilbyr også `applyCrisesToColonists()` for å anvende alle kriser i en modul på en samling kolonister samtidig.

**CrisisFactory** er et fabrikkverktøy som kan være nyttig ved oppretting av `AbstractCrisis`.

**CrisisDispatchQueue** er ikke tilknyttet de andre delene.

## Delvis klassediagram

![delvis klassediagram](class-diagram-part3.png)

## Spesialitetmodifikatorer

Ulike kriser påvirker spesialiteter ulikt – se klasse-JavaDocs for spesifikke modifikatorverdier.

## Sammenheng med andre deler

- **Del 2**: Kriser påvirker kolonister forvaltet av [`HabitatManager`](../part2/README.md) via grensesnittet [`IColonist`](../../../no/ntnu/tdt4100/IColonist.java); kriser spores etter modul-ID.
- **Del 4**: Datafiler lest av [`ColonyDataReader`](../part4/README.md) kan spesifisere kriser som skal lastes inn i [`CrisisRegistry`](CrisisRegistry.java).
- **Del 5**: [`ColonyMonitor`](../part5/README.md) sjekker [`CrisisRegistry`](CrisisRegistry.java) for aktive kriser og varsler lyttere.
