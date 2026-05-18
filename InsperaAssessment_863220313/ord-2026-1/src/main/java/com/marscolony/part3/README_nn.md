# Del 3: Krisehandtering

## Oversikt

Denne delen består av ein del A og ein del B som er åtskilde.

Del A:

- [`CrisisDispatchQueue`](CrisisDispatchQueue.java) er ein separat, liten klasse med ein problematisk implementasjon. Oppgåva di er å debugge denne. Denne klassen vil ikkje bli brukt andre stader.

Del B:

*I rommet kan ting skje med andre ting. I dette tilfellet kan to ulike former for kriser oppstå i ein modul. Den eine påverkar berre kolonistar i ein modul, medan den andre påverkar både sjølve modulen og kolonistane inni den. Målet ditt er å implementere sjølve krisesystemet, og registeret som held oversikt over kriser som er registrerte.*

## Klassar som skal implementerast

1. **[`IsolationEvent`](IsolationEvent.java)** - Isoleringskrise med spesialitetsbaserte effektar for kolonistar, utvidar [`AbstractCrisis`](../../../no/ntnu/tdt4100/part3/AbstractCrisis.java)
2. **[`OxygenLeak`](OxygenLeak.java)** - Krise som påverkar modulen sitt oksygen pluss spesialitetsbaserte effektar for kolonistar, utvidar [`AbstractCrisis`](../../../no/ntnu/tdt4100/part3/AbstractCrisis.java)
3. **[`CrisisFactory`](CrisisFactory.java)** - Statisk fabrikk som lagar ulike `AbstractCrisis`-objekt basert på strenginndata – kan vere nyttig
4. **[`CrisisRegistry`](CrisisRegistry.java)** - Statisk register som held oversikt over alle aktive kriser på tvers av modular

## Gjevne klassar (må ikkje endrast)

| Klasse | Føremål |
|--------|---------|
| [`AbstractCrisis`](../../../no/ntnu/tdt4100/part3/AbstractCrisis.java) | Baseklasse som bruker Template Method-mønsteret |
| [`ColonyManagementException`](../../../no/ntnu/tdt4100/part3/ColonyManagementException.java) | Sjekka unntak for kriseoperasjonar |

## Korleis dei fungerer saman

**OxygenLeak** og **IsolationEvent** utvidar **AbstractCrisis** og implementerer `getSpecialtyModifiers()` for å definere korleis ulike kolonistspesialitetar blir påverka. Template Method i `AbstractCrisis` bruker desse modifikatorane til å rekne ut faktisk sanity-reduksjon når `affectColonist()` blir kalla.

**CrisisRegistry** er eit statisk verktøy som held oversikt over alle kriser på tvers av alle modular. Det tilbyr metodar for å registrere, løyse og søkje etter kriser. At det er statisk betyr at det er globalt tilgjengeleg og oppretth held tilstand for heile kolonien. Det tilbyr også `applyCrisesToColonists()` for å leggje til alle kriser i ein modul på ei samling kolonistar samstundes.

**CrisisFactory** er eit fabrikkverktøy som kan vere nyttig ved oppretting av `AbstractCrisis`.

**CrisisDispatchQueue** er ikkje tilknytt dei andre delane.

## Delvis klasse-diagram

![delvis klasse-diagram](class-diagram-part3.png)

## Spesialitetmodifikatorar

Ulike kriser påverkar spesialitetar ulikt – sjå klasse-JavaDocs for spesifikke modifikatorverdiar.

## Samanheng med andre delar

- **Del 2**: Kriser påverkar kolonistar forvalta av [`HabitatManager`](../part2/README_nn.md) via grensesnittet [`IColonist`](../../../no/ntnu/tdt4100/IColonist.java); kriser blir spora etter modul-ID.
- **Del 4**: Datafiler lesne av [`ColonyDataReader`](../part4/README_nn.md) kan spesifisere kriser som skal lastast inn i [`CrisisRegistry`](CrisisRegistry.java).
- **Del 5**: [`ColonyMonitor`](../part5/README.md) sjekkar [`CrisisRegistry`](CrisisRegistry.java) for aktive kriser og varslar lyttarar.
