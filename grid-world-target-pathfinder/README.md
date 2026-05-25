# Grid-World Target Pathfinder

This project explores pathfinding for an intelligent agent moving through a grid-world environment. The robot starts at the upper-left corner of a map and must reach a target tile while avoiding impassable wall tiles.

Unlike the cleaning robot project, this agent is focused on goal-directed search. The environment provides the robot with access to the target location and the layout of neighboring positions, allowing it to plan a route instead of wandering through the grid.

## Robot Implementation

The robot implementation contains an A* search strategy for choosing the next move toward the target. On each simulation step, the robot:

- Reads its current position and the target position.
- Uses the environment map to inspect neighboring positions.
- Ignores impassable wall tiles.
- Maintains a priority queue of candidate positions to explore.
- Tracks the cheapest known cost to reach each position.
- Uses Manhattan distance as the heuristic estimate to the target.
- Records where each explored position came from so the final path can be reconstructed.
- Backtracks from the target to identify the next immediate move.
- Returns a movement action: up, down, left, or right.

The result is a grid navigation agent that searches for a short path to the target rather than relying on random movement. If no valid path is available, the robot stays in place.

## Project Structure

- `src/` contains the Java source code.
- `bin/` contains compiled Java class files.
- `maps/` contains sample grid maps with clean spaces, walls, and target tiles.
- `config/` contains visualization settings.
- `test/` contains public test cases.

## Running the Project

Run the command-line simulation:

```bash
java -cp bin introai.pathfindingrobot.simulation.RunSimulation
```

Run the visual simulation:

```bash
java -cp bin introai.pathfindingrobot.simulation.VisualizeSimulation
```

If you edit the Java source files, recompile first:

```bash
javac -d bin $(find src -name "*.java")
```
