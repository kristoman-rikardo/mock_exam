# Part 5: The Lazy Monitor

So - we are finally here. Colonists can be safely tucked in their Modules, controlled by a `HabitatManager`(part2). Crises can, unfortunately, be stored in the `CrisisRegistry` (part3). Part4 made it possible to read a file, and populate these automatically. So, what is left? This is where the `ColonyMonitor` comes into play. This guy has three main tasks: 1: read data, 2: traverse crises and inform interested parties about it, and 3: send 'someone' to help colonists and modules in need.

## Class(es) to Implement

| Class | Description |
|---|---|
| **[`ColonyMonitor`](ColonyMonitor.java)** | A class with lots of work (but delegates most of it) |
| [`CrisisImpactApplier`](CrisisImpactApplier.java) | Someone you can set to do the 'heavy lifting' |
| [`SpecialistRepairService`](SpecialistRepairService.java) | A plugin that fixes colonists and modules |

## Provided Classes & Interfaces (Do Not Edit)

The `no.ntnu.tdt4100.part5` package provides the interfaces and ready-made repair services. 

### Interfaces

| Interface | Purpose |
|-----------|---------|
| [`IColonyListener`](../../../no/ntnu/tdt4100/part5/IColonyListener.java) | Single-method observer: `onCrisis(String moduleId, AbstractCrisis crisis)` |
| [`IColonyRepairService`](../../../no/ntnu/tdt4100/part5/IColonyRepairService.java) | Strategy for oxygen and sanity repairs. Two methods: `repairModuleOxygen(...)` and `repairColonistSanity(...)` |

### Ready-Made Repair Services

There are a couple of `IColonyRepairService` implementers existing already, as seen below. Your job is to make a third plugin, [`SpecialistRepairService`](SpecialistRepairService.java).

| Class | Purpose |
|-----------|---------|
| [`DefaultColonyRepairService`](../../../no/ntnu/tdt4100/part5/DefaultColonyRepairService.java) | Always restores oxygen to 100.0 and sanity to 100 |
| [`BasicRepairService`](../../../no/ntnu/tdt4100/part5/BasicRepairService.java) | Always adds 10 to oxygen and 10 to sanity |

## How It Works Together

```
Colonist Data (Part 2)       Crisis Data (Part 3)
       │                            │
       ▼                            ▼
┌─────────────────┐     ┌──────────────────┐
│  HabitatManager │     │  CrisisRegistry  │
│  (modules/O2/   │     │  (static map of  │
│   colonists)    │     │  module→crises)  │
└────────┬────────┘     └────────┬─────────┘
         │                       │
         │    ┌──────────────────┘
         │    │
         ▼    ▼
┌─────────────────────┐
│   ColonyMonitor     │
│                     │
│  Reads from both    │
│  state sources,     │
│  then distributes   │
│  work to others     │
└──────────┬──────────┘
           │
     ┌─────┴─────┐
     ▼           ▼
┌─────────┐  ┌──────────────────┐
│Listeners│  │  Repair Service  │
│         │  │                  │
│ React   │  │   Fixes colony   │
│ to      │  │   state based    │
│ crises  │  │   on its own     │
│         │  │   rules          │
└─────────┘  └──────────────────┘
```

### What Happens Between ColonyMonitor and Its Listeners (`checkColonyStatus`)

`ColonyMonitor` mediates between the `CrisisRegistry` (where crises are stored) and the `IColonyListener`s (which react to them). The monitor decides *when* notifications happen, and the listeners decide *what* to do with them. The key contract is that each crisis is handed off to all listeners once and then discarded. If no listeners are registered, crises simply disappear when `checkColonyStatus()` runs.

### What Happens Between ColonyMonitor and the Repair Service (`repairCriticalConditions`)

`ColonyMonitor` detects when the colony is in a bad state, but it once again refuses to do any actual work. It instead outsources this work to an `IColonyRepairService` it knows about. Work is split: monitor knows *when* to act, the service decides *how* to act.

## How do I test this thing!

See [`Main.java`](Main.java) for a the basics, but please change things according to your taste.

- `Main.java` does not use mocks; it runs actual implementation code and thus can fail on problems outside this part. This is especially critical here, seeing as we use stuff from parts 2, 3 AND 4! If you have loads of issues with your code, you might find the [provided tests](../../../../../test/java/no/ntnu/tdt4100/marscolony/part5/) especially helpful. 

## Connection to Other Parts

- **Part 2**: `HabitatManager` and `IColonist` provide the colony state (oxygen, sanity, module assignments)
- **Part 3**: `CrisisRegistry` (static) stores crises; `AbstractCrisis` defines how they affect colonists
- **Part 4**: `ColonyDataReader` loads data into the `HabitatManager` and `CrisisRegistry`
