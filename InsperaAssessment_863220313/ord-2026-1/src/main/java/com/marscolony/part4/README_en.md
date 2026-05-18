# Part 4: Data Loading

Your goal is to, through the use of a single class, read a file and populate a `HabitatManager` with modules and colonists, plus registering any potential crises that occur in the `CrisisRegistry` (part 5 takes care of stuff - part 4 just registers it).

## Classes to Implement

1. **[`ColonyDataReader`](ColonyDataReader.java)** - Reads colony data from streams and populates the system. There are two methods to implement: the constructor `ColonyDataReader(HabitatManager habitatManager)` and `readFromStream(InputStream inputStream)`. If you fail to implement the constructor the other method will fail (but it is easy).

## Data Format

Files contain colonists and crises in sections. See example: [`colony_data.txt`](../../../../../test/resources/colony_data.txt)
 - Format specifications are found in the JavaDoc in [`ColonyDataReader`](ColonyDataReader.java).


```
# COLONISTS
id,name,specialty,sanity,moduleId

# CRISES
type,moduleId,description
```

## Note on tests

There is intentional freedom in how you solve the reading. The tests attempt to isolate part 4 from earlier code. They have been tested against various 'common' solutions, but there may still be cases where they fail even though the code is correct. Trust yourself. Use Main.

## Example Usage

See [`Main.java`](Main.java) for a runnable demo of data loading and integration.

**Note:**

- You are welcome to add to this file for your own testing and exploration.
- This file does not use mocks or stubs; it runs your actual implementation code, which is also tested in other folders where applicable.

## Connection to Other Parts

- **Part 2**: Populates [`HabitatManager`](../part2/README_en.md) with colonists and modules
- **Part 3**: Populates [`CrisisRegistry`](../part3/README_en.md) with crisis objects
- **Part 5**: Enables [`ColonyMonitor.loadScenario()`](../part5/README.md) to load different colony configurations
