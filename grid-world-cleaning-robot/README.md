# Grid-World Cleaning Robot

This project explores a simple artificial intelligence agent in a grid-world cleaning environment. The robot can sense its current tile and neighboring tiles, then choose actions such as cleaning, moving up, moving down, moving left, or moving right.

The main idea is to test how a simple-reflex agent can make decisions with limited local information. The implemented robot cleans dirty tiles, prioritizes nearby dirty spaces, tracks visited locations, and uses randomized movement when it needs to keep exploring. The simulation measures how much of the environment the robot is able to clean.

## Robot Implementation

The robot implementation contains the decision-making logic for the cleaning agent. On each simulation step, the robot:

- Reads the status of its current tile and neighboring tiles above, below, left, and right.
- Cleans the current tile if it is dirty.
- Moves toward an adjacent dirty tile when one is available.
- Tracks visited positions so it can prefer unexplored spaces.
- Randomly chooses between valid unvisited moves when there is no immediately dirty neighbor.
- Falls back to any valid movement if all nearby spaces have already been visited.
- Does nothing only when it has no valid move.

This makes the robot a simple reflex-style agent with a small amount of memory. It does not plan a full path through the map, but it combines local sensing with visited-position tracking to explore and clean more effectively.

## Project Structure

- `src/` contains the Java source code.
- `bin/` contains compiled Java class files.
- `maps/` contains sample grid-world maps.
- `config/` contains visualization settings.
- `test/` contains public test cases.

## Running the Project

Run the command-line simulation:

```bash
java -cp bin introai.cleaningrobot.simulation.RunSimulation
```

Run the visual simulation:

```bash
java -cp bin introai.cleaningrobot.simulation.VisualizeSimulation
```

If you edit the Java source files, recompile first:

```bash
javac -d bin $(find src -name "*.java")
```
