# Del 4: Datalasting

Målet ditt er å, ved hjelp av en enkelt klasse, lese en fil og fylle en `HabitatManager` med moduler og kolonister, pluss å registrere eventuelle kriser i `CrisisRegistry` (del 5 tar seg av resten – del 4 registrerer bare).

## Klasser som skal implementeres

1. **[`ColonyDataReader`](ColonyDataReader.java)** - Leser kolonidata fra strømmer og fyller systemet. Det er to metoder som skal implementeres: konstruktøren `ColonyDataReader(HabitatManager habitatManager)` og `readFromStream(InputStream inputStream)`. Hvis du ikke implementerer konstruktøren, vil den andre metoden feile (men den er lett).

## Dataformat

Filer inneholder kolonister og kriser i seksjoner. Se eksempel: [`colony_data.txt`](../../../../../test/resources/colony_data.txt)
 - Formatspesifikasjoner finnes i JavaDoc i [`ColonyDataReader`](ColonyDataReader.java).


```
# COLONISTS
id,name,specialty,sanity,moduleId

# CRISES
type,moduleId,description
```

## Merknad om tester

Det er intensjonell frihet i hvordan man løse lesingen. Testene forsøker å isolere del 4 fra tidligere kode. De har blitt testet for ulike 'vanlige' løsninger, men det kan allikevel være noen som gjør at de feiler selv om koden er korrekt. Stol på deg selv. Bruk Main.

## Eksempel på bruk

Se [`Main.java`](Main.java) for et kjørbart demo av datalasting og integrasjon.

**Merk:**

- Du er velkommen til å legge til i denne filen for egen testing og utforskning.
- Denne filen bruker ikke mock- eller stub-objekter; den kjører faktisk implementasjonskoden din, som også testes i andre mapper der det er aktuelt.

## Sammenheng med andre deler

- **Del 2**: Fyller [`HabitatManager`](../part2/README.md) med kolonister og moduler
- **Del 3**: Fyller [`CrisisRegistry`](../part3/README.md) med kriseobjekter
- **Del 5**: Gjør [`ColonyMonitor.loadScenario()`](../part5/README.md) i stand til å laste ulike kolonikonfigurasjoner
