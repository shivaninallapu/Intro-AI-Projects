package introai.cleaningrobot.agent;

import introai.cleaningrobot.environment.Action;
import introai.cleaningrobot.environment.Environment;
import introai.cleaningrobot.environment.Position;
import introai.cleaningrobot.environment.Tile;
import introai.cleaningrobot.environment.TileStatus;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
  Represents a simple-reflex agent cleaning a particular room.
  The robot only has one sensor - the ability to retrieve the
  the status of all its neighboring tiles, including itself.
 */
public class Robot {
  private Environment env;
  /** keep track on unvisited tiles to remove excessive repetition */
  private Set<String> visited = new HashSet<>();

  /** Initializes a Robot on a specific tile in the environment. */
  public Robot(Environment env) { 
    this.env = env;
  }
  
  /** Generates a key for a tile based on its existing position coordinates. */
  private static String key(int row, int col) {
	    return row + "," + col;
}
  
  /** get the neightbor keys using offset*/
  private static String neighborKey(Position curr, int row, int col) {
	   return key(curr.getRow() + row, curr.getCol() + col);
  }

  /*
    Grid-World Cleaning Robot - Modify the getAction method below in order to
    simulate the passage of a single time-step. At each time-step, the Robot 
    decides whether to clean the current tile or move tiles.

    Your task for this Problem Set is to modify the method below such that
    the Robot agent is able to clean at least 70% of the available tiles on
    a given Environment. 5 out of the 10 graded test cases, with explanations
    on how to create new Environments, are available under the test package.

    This method should return a single Action from the Action class.
      - Action.CLEAN
      - Action.DO_NOTHING
      - Action.MOVE_UP
      - Action.MOVE_DOWN
      - Action.MOVE_LEFT
      - Action.MOVE_RIGHT
   */

  /**
   *  The algorithm works like this: 
   *  1) It marks the current tile as visited to avoid unnecessary repetition.
   *  2) If the current tile is DIRTY, it cleans it
   *  3) If any neighboring tiles are DIRTY, the Robot moves to the first dirty tile found in the
 *    imposed order: RIGHT, DOWN, LEFT, UP.
 *    4)If no dirty tiles are next to the Robot, the Robot moves to a neighboring tiles is available
 *    (not impassable) and have not been visited yet. Among valid moves, the robot picks 
 *    one at random to reduce repetitive movement patterns.
 *    5)Next if all the neighbors are either visited or impassable, the Robot chooses randomly among
 *    any remaining valid tiles to go to
 *    6)Finally, the robots if the robot is completely surrounded by impassable tiles, it does nothing 
 *    
 *    Overall this approach balances order and randomness. I believe a bit of randomness is important to 
 *    avoid the robot getting stuck in loops or repeatedly visiting the same tiles 
   */
  public Action getAction() {
    /* This example code demonstrates the available methods and actions, such as
     * retrieving its senses (neighbor tiles), getting the status of those tiles,
     * and returning the different available Actions env.getNeighboringTiles(this)
     * will return a Map with key-value pairs for each neighbor, using a String
     * key for a Tile value
     */
    Map<String, Tile> positions = env.getNeighborTiles(this);
    Tile self = positions.get("self");
    Tile above = positions.get("above"); // Either a Tile object or null
    Tile below = positions.get("below"); // Either a Tile object or null
    Tile left = positions.get("left");   // Either a Tile object or null
    Tile right = positions.get("right"); // Either a Tile object or null

    //get current position
    Position currentPosition = env.getRobotPosition(this);

    //current tile is marked a visited 
    Position cur = env.getRobotPosition(this);
    visited.add(key(cur.getRow(), cur.getCol()));
    
    System.out.println("self: " + self);
    System.out.println("above: " + above);
    System.out.println("left: " + left);
    System.out.println("below: " + below);
    System.out.println("right: " + right);

    // getStatus will return TileStatus of the agent's current Position,
    // which can be either DIRTY, CLEAN, or IMPASSABLE
    if (self.getStatus() == TileStatus.DIRTY) {
      return Action.CLEAN;
    } 
    
    //looks for dirty in the order: RIGHT, DOWN, LEFT, UP
    if (right != null && right.getStatus() == TileStatus.DIRTY) {
    	return Action.MOVE_RIGHT;
    }
    	
    if (below  != null && below.getStatus()  == TileStatus.DIRTY) {
    	return Action.MOVE_DOWN;
    }
    if (left  != null && left.getStatus()  == TileStatus.DIRTY) {
    	return Action.MOVE_LEFT;
    
    }
    if (above    != null && above.getStatus() == TileStatus.DIRTY) {
    	return Action.MOVE_UP;
    
    }

   
    
    //after if there a no dirty tiles near the robot then we move randomly (only visiting unvisited ones)
 // this will help remove the issue of repeated back and forth of same tiles 
    java.util.List<Action> possibleMoves = new java.util.ArrayList<>();

    if (right != null && right.getStatus() != TileStatus.IMPASSABLE
            && !visited.contains(neighborKey(cur, 0, +1))) {
        possibleMoves.add(Action.MOVE_RIGHT);
    }
    if (below != null && below.getStatus() != TileStatus.IMPASSABLE
            && !visited.contains(neighborKey(cur, +1, 0))) {
        possibleMoves.add(Action.MOVE_DOWN);
    }
    if (left != null && left.getStatus() != TileStatus.IMPASSABLE
            && !visited.contains(neighborKey(cur, 0, -1))) {
        possibleMoves.add(Action.MOVE_LEFT);
    }
    if (above != null && above.getStatus() != TileStatus.IMPASSABLE
            && !visited.contains(neighborKey(cur, -1, 0))) {
        possibleMoves.add(Action.MOVE_UP);
    }

    // If there are valid unvisited moves, choose one randomly
    if (!possibleMoves.isEmpty()) {
        java.util.Collections.shuffle(possibleMoves);
        return possibleMoves.get(0);
    }

    // 4.if all the neighbors have been visited, move randomly among the valid tiles
    java.util.List<Action> fallbackMoves = new java.util.ArrayList<>();
    if (right != null && right.getStatus() != TileStatus.IMPASSABLE) {
    	fallbackMoves.add(Action.MOVE_RIGHT);
    }
    if (below != null && below.getStatus() != TileStatus.IMPASSABLE) {
    	fallbackMoves.add(Action.MOVE_DOWN);
    }
    if (left != null && left.getStatus() != TileStatus.IMPASSABLE) {
    	fallbackMoves.add(Action.MOVE_LEFT);
    }
    if (above != null && above.getStatus() != TileStatus.IMPASSABLE) {
    	fallbackMoves.add(Action.MOVE_UP);
    }

    if (!fallbackMoves.isEmpty()) {
        java.util.Collections.shuffle(fallbackMoves);
        return fallbackMoves.get(0);
    }
   
    
    //final use case: if the robot is stuck(surrounded by impassable tile)
    return Action.DO_NOTHING;
  }

  @Override
  public String toString() {
    return "Robot [neighbors=" + env.getNeighborTiles(this) + "]";
  }
}