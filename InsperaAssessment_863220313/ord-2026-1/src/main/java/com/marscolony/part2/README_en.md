# Part 2: Colony Foundation

## Overview

This part establishes the core colony structure: *colonists* living in habitat *modules* managed through a central *habitat manager*.

## Classes to Implement

1. **[`Colonist`](Colonist.java)** - Represents a person living in the colony with id, name, specialty, and sanity
2. **[`Module`](Module.java)** - Represents a habitat module with oxygen level and assigned colonists
3. **[`HabitatManager`](HabitatManager.java)** - Manages collection of modules and their colonists

Note: While encapsulation is important everywhere, we will only enforce this (and ask for it) in part2. In part2, *any* returned value should be protected by some form of defensive copy where applicable. Do not expose your class fields.

## Provided Classes  (Do Not Edit)

The `no.ntnu.tdt4100` package provides all required interfaces and extra classes. These are reference implementations provided by the course and must not be modified.

| Interface | Purpose |
|-----------|---------|
| [`IColonist`](../../../no/ntnu/tdt4100/IColonist.java) | Colonist interface with basic properties and sanity management |
| [`IModule`](../../../no/ntnu/tdt4100/IModule.java) | Module interface for habitat units |
| [`IHabitatManager`](../../../no/ntnu/tdt4100/IHabitatManager.java) | Manager interface for modules and colonists |
| [`Specialty`](../../../no/ntnu/tdt4100/Specialty.java) | Colonist professions (ENGINEER, DOCTOR, BOTANIST, PILOT) |
| Some form of [`validator`](../../../no/ntnu/tdt4100/ValidationUtils.java)... | Hmm, might come in handy |

## How They Work Together

**Colonist** represents individuals with personal attributes and sanity state (which can be changed within some boundaries).

**Module** represents a habitat that contains a set of colonists, it tracks its oxygen level.

**HabitatManager** is the central coordinator:

- Tracks all modules in the colony
- Various module and colonist assignments
- Provides queries: about the modules and colonists in them

The hierarchy: `HabitatManager` manages multiple `Module` objects, each containing multiple `Colonist` objects.

![class diagram](class-diagram-part2.png)

## Example Usage

See [`Main.java`](Main.java) for examples of creating colonists, modules, and managing assignments.

**Note:**
- You are encouraged to add to this file as much as you like for your own testing and experimentation.
- This file does not use mocks or stubs; it runs your actual implementation code, which is also tested in other folders where applicable.
- In part2 this causes no issues, but beware for later.

## Connection to Other Parts

- **Part 3**: Crises managed by [`CrisisRegistry`](../part3/README_en.md) affect colonists (via [`IColonist`](../../../no/ntnu/tdt4100/IColonist.java)) and module oxygen levels.
- **Part 4**: Data files parsed by [`ColonyDataReader`](../part4/README_en.md) populate the colony structure (modules and colonists).
- **Part 5**: [`ColonyMonitor`](../part5/README.md) tracks colony events and alerts using the habitat manager and event listeners.
