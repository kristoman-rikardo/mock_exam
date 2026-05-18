# Part 3: Crisis Management

## Overview

This part consists of a part A and a part B that are separate.

Part A:

- [`CrisisDispatchQueue`](CrisisDispatchQueue.java) is a separate, small class with a problematic implementation. Your work is to debug this. This class will not be used elsewhere.

Part B:

*In space, stuff can happen to other stuff. In this case, two different forms of crises can occur to a module. One of them affects only Colonists in a module, while the other one affects both the module itself and the colonists inside it. Your goal is to implement the system crises themselves, and the registry that keeps track of which crises have been registered.*

## Classes to Implement

1. **[`IsolationEvent`](IsolationEvent.java)** - Isolation crisis with specialty-based effects for Colonists, extends [`AbstractCrisis`](../../../no/ntnu/tdt4100/part3/AbstractCrisis.java)
2. **[`OxygenLeak`](OxygenLeak.java)** - Crisis affecting module oxygen plus specialty-based effects for Colonists, extends [`AbstractCrisis`](../../../no/ntnu/tdt4100/part3/AbstractCrisis.java)
3. **[`CrisisFactory`](CrisisFactory.java)** - Static factory that creates different `AbstractCrisis` objects based on string input - might be handy
4. **[`CrisisRegistry`](CrisisRegistry.java)** - Static registry tracking all active crises across modules

## Provided Classes (Do Not Edit)

| Class | Purpose |
|-------|---------|
| [`AbstractCrisis`](../../../no/ntnu/tdt4100/part3/AbstractCrisis.java) | Base class using Template Method pattern |
| [`ColonyManagementException`](../../../no/ntnu/tdt4100/part3/ColonyManagementException.java) | Checked exception for crisis operations |

## How They Work Together

**OxygenLeak** and **IsolationEvent** extend **AbstractCrisis** and implement `getSpecialtyModifiers()` to define how different colonist specialties are affected. The Template Method in `AbstractCrisis` uses these modifiers to calculate actual sanity reduction when `affectColonist()` is called.

**CrisisRegistry** is a static utility that tracks all crises across all modules. It provides methods to register, resolve, and query crises. Being static means it's globally accessible and maintains state for the entire colony. It also provides `applyCrisesToColonists()` to apply all crises in a module to a collection of colonists at once.

**CrisisFactory** is a factory tool that can be helpful in creating `AbstractCrisis`.

**CrisisDispatchQueue** is not connected to the other parts.

## Partial class diagram

![partial class diagram](class-diagram-part3.png)

## Specialty Modifiers

Different crises affect specialties differently - see class JavaDocs for specific modifier values.

## Connection to Other Parts

- **Part 2**: Crises affect colonists managed by [`HabitatManager`](../part2/README_en.md) via the [`IColonist`](../../../no/ntnu/tdt4100/IColonist.java) interface; crises are tracked by module ID.
- **Part 4**: Data files parsed by [`ColonyDataReader`](../part4/README_en.md) can specify crises to load into [`CrisisRegistry`](CrisisRegistry.java).
- **Part 5**: [`ColonyMonitor`](../part5/README.md) checks [`CrisisRegistry`](CrisisRegistry.java) for active crises and notifies listeners.
