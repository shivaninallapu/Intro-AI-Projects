# Connect Four Game Agent

This project explores adversarial game-playing in a Connect Four environment. The board is a standard 6-row by 7-column grid, and two agents alternate turns dropping red or yellow markers into valid columns.

The environment handles the game mechanics: valid moves, piece placement, turn order, win detection, draw detection, and board cloning for move simulation. The project also includes several example agents that demonstrate different decision styles.

## Agent Implementation

The main editable agent is `StudentRobot`. In the current version, this agent is a starter implementation that always chooses column `0`.

The project also contains example agents for comparison:

- `RandomRobot` chooses randomly from available columns.
- `VerticalRobot` prioritizes moves in one column.
- `HorizontalRobot` follows a horizontal placement pattern.
- `GreedyRobot` evaluates possible moves by counting adjacent matching pieces.
- `LazyRobot` provides a minimal baseline behavior.

The shared `Robot` base class provides access to the environment, the agent role, and a `perceive` helper that previews how the board would look after dropping a marker into a column. These pieces make the project a foundation for experimenting with stronger Connect Four strategies such as blocking immediate threats, detecting winning moves, or building a minimax search.

## Project Structure

- `src/` contains the Java source code.
- `config/` contains visualization settings.
- `test/` contains public test cases.
- `simulation/` classes run the command-line and visual versions of the game.

## Running the Project

Run the command-line simulation:

```bash
java -cp bin introai.connectfour.simulation.RunSimulation
```

Run the visual simulation:

```bash
java -cp bin introai.connectfour.simulation.VisualizeSimulation
```

If you edit the Java source files, recompile first:

```bash
javac -d bin $(find src -name "*.java")
```
