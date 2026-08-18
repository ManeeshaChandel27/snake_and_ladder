# Snake and Ladder - Low Level Design

A console-based Snake and Ladder game in Java, designed around the Strategy, Factory and Observer patterns so that board setup and win rules can be swapped out independently.

## Design

- `Game` orchestrates turns using a `Deque<Player>` — the current player is popped, and pushed back to the tail if the game continues.
- `Board` owns the grid size and a `Map<Integer, BoardEntity>` of snakes/ladders keyed by their start square, and delegates its own setup to a `SetupStrategy`.
- `BoardEntity` is the abstract base for `Snake` (moves a player down) and `Ladder` (moves a player up).
- `SetupStrategy` is an abstract strategy for populating a `Board`, with three implementations:
  - `StandardStrat` — the classic fixed board layout.
  - `RandomBoardStrat` — random snake/ladder counts and positions scaled by `Difficulty`.
  - `CustomCountStrat` — caller-specified counts, either at explicit positions or randomly placed.
- `Rules` is an abstract strategy (`isValidMove`, `calcNewPos`, `checkWin`) implemented by `StandardRules`, keeping win/move logic out of `Game`.
- `IObserver` / `ConsoleNotifier` implement the Observer pattern so `Game` can broadcast events (snake bites, ladder climbs, wins) without knowing who's listening.
- `GameFactory` builds a fully wired `Game` (`Board` + `Dice` + `Rules`) from a board size, dice face count and `SetupStrategy`.

![Snake and Ladder UML](https://github.com/user-attachments/assets/72b669d3-f79b-4350-b34f-6da21868e7b3)

## Run it

```bash
mvn compile
mvn -q exec:java -Dexec.mainClass=org.example.Main
```

or run `org.example.Main` directly from your IDE. Dice rolls are simulated automatically until a player reaches the final square.
