# Del 5: Den late monitoren

Så – vi er endelig her. Kolonistane kan trygt plasserast i modulane sine, styrt av ein `HabitatManager` (del 2). Kriser kan, dessverre, lagrast i `CrisisRegistry` (del 3). Del 4 gjorde det mogleg å lesa ei fil og fylle desse automatisk. Så, kva er att? Det er her `ColonyMonitor` kjem inn. Denne har tre hovedoppgåver: 1: lesa data, 2: gå gjennom kriser og informera interesserte partar om det, og 3: senda «nokon» for å hjelpa kolonistar og modular i nød.

## Klassar som skal implementerast

| Klasse | Skildring |
|---|---|
| **[`ColonyMonitor`](ColonyMonitor.java)** | Ein klasse med masse jobb (men set bort det meste) |
| [`CrisisImpactApplier`](CrisisImpactApplier.java) | Nokon du kan setja til å gjera «grovarbeidet» |
| [`SpecialistRepairService`](SpecialistRepairService.java) | Ein plugin som fiksar kolonistar og modular |

## Tilgjengelege klassar og grensesnitt (ikkje endra)

Pakka `no.ntnu.tdt4100.part5` tilbyr grensesnitt og eit par ferdiglaga reparasjonstenester.

### Grensesnitt

| Grensesnitt | Føremål |
|-----------|---------|
| [`IColonyListener`](../../../no/ntnu/tdt4100/part5/IColonyListener.java) | Einkeltmetode-observer: `onCrisis(String moduleId, AbstractCrisis crisis)` |
| [`IColonyRepairService`](../../../no/ntnu/tdt4100/part5/IColonyRepairService.java) | Strategi for oksygen- og sanity-reparasjonar. To metodar: `repairModuleOxygen(...)` og `repairColonistSanity(...)` |

### Ferdiglaga reparasjonstenester

Det finst alt eit par `IColonyRepairService`-implementasjonar, som du ser under. Jobben din er å laga ein tredje plugin, [`SpecialistRepairService`](SpecialistRepairService.java).

| Klasse | Føremål |
|-----------|---------|
| [`DefaultColonyRepairService`](../../../no/ntnu/tdt4100/part5/DefaultColonyRepairService.java) | Gjenopprettar alltid oksygen til 100,0 og sanity til 100 |
| [`BasicRepairService`](../../../no/ntnu/tdt4100/part5/BasicRepairService.java) | Legg alltid til 10 på oksygen og 10 på sanity |

## Korleis det heng saman

```
Kolonistdata (Del 2)       Krisedata (Del 3)
       │                            │
       ▼                            ▼
┌─────────────────┐     ┌──────────────────┐
│  HabitatManager │     │  CrisisRegistry  │
│  (modular/O2/   │     │  (statisk kart   │
│   kolonistar)   │     │  over modul→     │
│                 │     │   kriser)        │
└────────┬────────┘     └────────┬─────────┘
         │                       │
         │    ┌──────────────────┘
         │    │
         ▼    ▼
┌─────────────────────┐
│   ColonyMonitor     │
│                     │
│  Les frå begge      │
│  tilstandskilder,   │
│  og fordeler        │
│  arbeidet til andre │
└──────────┬──────────┘
           │
     ┌─────┴─────┐
     ▼           ▼
┌─────────┐  ┌──────────────────┐
│Lyttere  │  │  Reparasjons-    │
│         │  │  teneste         │
│ Reagerer│  │                  │
│ på      │  │   Rettar opp     │
│ kriser  │  │   kolonitilstand │
│         │  │   basert på      │
│         │  │   egne reglar    │
└─────────┘  └──────────────────┘
```

### Kva som skjer mellom ColonyMonitor og lytarane (`checkColonyStatus`)

`ColonyMonitor` formidlar mellom `CrisisRegistry` (kor kriser lagrast) og `IColonyListener`-ane (som reagerer på dei). Overvakinga bestem *når* varsling skjer, og lytarane bestem *kva* dei skal gjera med dei. Den viktige kontrakten er at kvar krise blir overlevert til alle lytarar éin gong, og deretter forkasta. Viss ingen lytarar er registrerte, forsvinn kriser berre når `checkColonyStatus()` køyrer.

### Kva som skjer mellom ColonyMonitor og reparasjonstenesta (`repairCriticalConditions`)

`ColonyMonitor` oppdagar når kolonien er i ein dårleg tilstand, men ein gong til nektar han å gjera faktisk arbeid. I staden set han ut dette arbeidet til ein `IColonyRepairService` han kjenner til. Arbeidet er delt: monitoren veit *når* det skal handlast, tenesta bestem *korleis* det skal handlast.

## Korleis testar eg dette!

Sjå [`Main.java`](Main.java) for det grunnleggjande, men endra gjerne ting etter din eigen smak.

- `Main.java` bruker ikkje mocks; han køyrer faktisk implementasjonskode og kan difor feila på problem utanfor denne delen. Dette er spesielt viktig her, sidan vi bruker ting frå del 2, 3 OG 4! Viss du har massevis av problem med koden din, kan du finna [dei førebune testane](../../../../../test/java/no/ntnu/tdt4100/marscolony/part5/) spesielt nyttige.

## Samanheng med andre deler

- **Del 2**: `HabitatManager` og `IColonist` gjev kolonitilstanden (oksygen, sanity, modultildelingar)
- **Del 3**: `CrisisRegistry` (statisk) lagrar kriser; `AbstractCrisis` definerer korleis dei påverkar kolonistar
- **Del 4**: `ColonyDataReader` lastar data inn i `HabitatManager` og `CrisisRegistry`
