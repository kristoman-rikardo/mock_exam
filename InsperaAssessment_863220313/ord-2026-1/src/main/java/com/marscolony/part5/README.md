# Del 5: Den slappe monitoren

Så – vi er endelig her. Kolonistene kan trygt plasseres i modulene sine, styrt av en `HabitatManager` (del 2). Kriser kan, dessverre, lagres i `CrisisRegistry` (del 3). Del 4 gjorde det mulig å lese en fil og fylle disse automatisk. Så, hva er igjen? Det er her `ColonyMonitor` kommer inn. Denne har tre hovedoppgaver: 1: lese data, 2: gå gjennom kriser og informere interesserte parter om det, og 3: sende «noen» for å hjelpe kolonister og moduler i nød.

## Klasser som skal implementeres

| Klasse | Beskrivelse |
|---|---|
| **[`ColonyMonitor`](ColonyMonitor.java)** | En sånn klasse som har masse jobb (men setter bort det meste) |
| [`CrisisImpactApplier`](CrisisImpactApplier.java) | En som man kan sette til å gjøre 'grovarbeidet' |
| [`SpecialistRepairService`](SpecialistRepairService.java) | En plugin som fikser kolonister og moduler |

## Tilgjengelige klasser og grensesnitt (ikke endre)

Pakken `no.ntnu.tdt4100.part5` tilbyr grensesnitt og et par ferdiglagede reparasjonstjenester.

### Grensesnitt

| Grensesnitt | Formål |
|-----------|---------|
| [`IColonyListener`](../../../no/ntnu/tdt4100/part5/IColonyListener.java) | Enkeltmetode-observer: `onCrisis(String moduleId, AbstractCrisis crisis)` |
| [`IColonyRepairService`](../../../no/ntnu/tdt4100/part5/IColonyRepairService.java) | Strategi for oksygen- og sanity-reparasjoner. To metoder: `repairModuleOxygen(...)` og `repairColonistSanity(...)` |

### Ferdiglagede reparasjonstjenester

Det finnes allerede et par `IColonyRepairService`-implementasjoner, som du ser under. Jobben din er å lage en tredje plugin, [`SpecialistRepairService`](SpecialistRepairService.java).

| Klasse | Formål |
|-----------|---------|
| [`DefaultColonyRepairService`](../../../no/ntnu/tdt4100/part5/DefaultColonyRepairService.java) | Gjenoppretter alltid oksygen til 100,0 og sanity til 100 |
| [`BasicRepairService`](../../../no/ntnu/tdt4100/part5/BasicRepairService.java) | Legger alltid til 10 på oksygen og 10 på sanity |

## Hvordan det henger sammen

```
Kolonistdata (Del 2)       Kriesdata (Del 3)
       │                            │
       ▼                            ▼
┌─────────────────┐     ┌──────────────────┐
│  HabitatManager │     │  CrisisRegistry  │
│  (moduler/O2/   │     │  (statisk kart   │
│   kolonister)   │     │  over modul→     │
│                 │     │   kriser)        │
└────────┬────────┘     └────────┬─────────┘
         │                       │
         │    ┌──────────────────┘
         │    │
         ▼    ▼
┌─────────────────────┐
│   ColonyMonitor     │
│                     │
│  Leser fra begge    │
│  tilstandskilder,   │
│  og fordeler        │
│  arbeid til andre   │
└──────────┬──────────┘
           │
     ┌─────┴─────┐
     ▼           ▼
┌─────────┐  ┌──────────────────┐
│Lyttere  │  │  Reparasjons-    │
│         │  │  tjeneste        │
│ Reagerer│  │                  │
│ på      │  │   Retter opp     │
│ kriser  │  │   kolonitilstand │
│         │  │   basert på      │
│         │  │   egne regler    │
└─────────┘  └──────────────────┘
```

### Hva som skjer mellom ColonyMonitor og lytterne (`checkColonyStatus`)

`ColonyMonitor` leter igjennom `CrisisRegistry` (hvor kriser lagres). Hvis den finner noen så informerer den `IColonyListener`-ene (som reagerer på dem). CM bestemmer *når* varsling skjer, og lytterne bestemmer *hva* de skal gjøre med dem. Hver krise overleveres til alle lyttere én gang, og deretter skal krisene fjernes. Hvis ingen lyttere er registrert når `checkColonyStatus()` kjører skal krisene bare fjernes.

### Hva som skjer mellom ColonyMonitor og reparasjonstjenesten (`repairCriticalConditions`)

`ColonyMonitor` oppdager når kolonien er i en dårlig tilstand, men nok en gang nekter den å gjøre faktisk arbeid. I stedet setter den ut dette arbeidet til en `IColonyRepairService` den kjenner til. Arbeidet er delt: overvåkeren vet *når* det skal handles, tjenesten bestemmer *hvordan* det skal handles.

## Hvordan tester jeg dette!

Se [`Main.java`](Main.java) for det grunnleggende, men endre gjerne ting etter din egen smak.

- `Main.java` bruker ikke mocks; den kjører faktisk implementasjonskode og kan derfor feile på problemer utenfor denne delen. Dette er spesielt viktig her, siden vi bruker ting fra del 2, 3 OG 4! Hvis du har massevis av problemer med koden din, kan du finne [de forberedte testene](../../../../../test/java/no/ntnu/tdt4100/marscolony/part5/) spesielt nyttige.

## Sammenheng med andre deler

- **Del 2**: `HabitatManager` og `IColonist` gir kolonitilstanden (oksygen, sanity, modultildelinger)
- **Del 3**: `CrisisRegistry` (statisk) lagrer kriser; `AbstractCrisis` definerer hvordan disse påvirker kolonister
- **Del 4**: `ColonyDataReader` laster data inn i `HabitatManager` og `CrisisRegistry`
