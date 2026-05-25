# Simulated Annealing Assignment Optimizer

This project explores heuristic optimization for a linear assignment problem. The input is a matrix of values where each row represents a task, each column represents a worker, and each cell stores the score for assigning that worker to that task.

The goal is to find a valid one-to-one assignment that maximizes the total score. Because the number of possible assignments grows factorially as the matrix gets larger, this project uses a metaheuristic search method instead of brute force.

## Solver Implementation

The solver implementation uses simulated annealing to search for high-scoring worker-task configurations. On each update step, the solver:

- Starts from a valid assignment where each worker is paired with one task.
- Creates a neighboring configuration by swapping two task assignments.
- Calculates the current score and candidate score.
- Accepts better candidates immediately.
- Sometimes accepts worse candidates based on a probability controlled by the current temperature.
- Gradually lowers the temperature using a cooling rate.
- Tracks the best configuration observed during the search.
- Returns the best known assignment after the simulation completes.

This approach balances exploration and exploitation. Early in the search, the solver can move through weaker configurations to escape local maxima. Later, as the temperature cools, it becomes more selective and settles around stronger assignments.

## Project Structure

- `src/` contains the Java source code.
- `bin/` contains compiled Java class files.
- `inputs/` contains sample assignment matrices.
- `outputs/` contains CSV traces of configurations explored during runs.
- `config/` contains visualization settings.
- `test/` contains public test cases.

## Running the Project

Run the command-line simulation:

```bash
java -cp bin introai.assignmentoptimizer.simulation.RunSimulation
```

Run the visual simulation:

```bash
java -cp bin introai.assignmentoptimizer.simulation.VisualizeSimulation
```

If you edit the Java source files, recompile first:

```bash
javac -d bin $(find src -name "*.java")
```
