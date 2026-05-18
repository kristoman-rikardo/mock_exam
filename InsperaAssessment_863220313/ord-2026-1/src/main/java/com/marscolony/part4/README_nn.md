# Del 4: Datalasting

Målet ditt er å, ved hjelp av ein enkelt klasse, lese ei fil og fylle ein `HabitatManager` med modular og kolonistar, pluss å registrere eventuelle kriser i `CrisisRegistry` (del 5 tek seg av resten – del 4 registrerer berre).

## Klassar som skal implementerast

1. **[`ColonyDataReader`](ColonyDataReader.java)** - Les kolonidata fra strømmer og fyller systemet. Det er to metodar som skal implementerast: konstruktøren `ColonyDataReader(HabitatManager habitatManager)` og `readFromStream(InputStream inputStream)`. Viss du ikkje implementerer konstruktøren, vil den andre metoden feile (men han er lett).

## Dataformat

Filer inneheld kolonistar og kriser i seksjonar. Sjå døme: [`colony_data.txt`](../../../../../test/resources/colony_data.txt)
 - Formatspesifikasjonar finst i JavaDoc i [`ColonyDataReader`](ColonyDataReader.java).


```
# COLONISTS
id,name,specialty,sanity,moduleId

# CRISES
type,moduleId,description
```

## Merknad om testar

Det er meininga at ein skal ha friheit i korleis ein løyser lesinga. Testane freistar å isolera del 4 frå tidlegare kode. Dei har blitt testa for ulike 'vanlege' løysingar, men det kan likevel vera nokre som gjer at dei feilar sjølv om koden er korrekt. Stol på deg sjølv. Bruk Main.

## Døme på bruk

Sjå [`Main.java`](Main.java) for eit køyrbart demo av datalasting og integrasjon.

**Merk:**

- Du er velkomen til å leggje til i denne fila for eigen testing og utforsking.
- Denne fila bruker ikkje mock- eller stub-objekt; ho køyrer faktisk implementasjonskoden din, som også blir testa i andre mapper der det er aktuelt.

## Samanheng med andre delar

- **Del 2**: Fyller [`HabitatManager`](../part2/README_nn.md) med kolonistar og modular
- **Del 3**: Fyller [`CrisisRegistry`](../part3/README_nn.md) med kriseobjekt
- **Del 5**: Gjer [`ColonyMonitor.loadScenario()`](../part5/README.md) i stand til å laste ulike kolonikonfigurasjonar
