package introai.pathfindingrobot.agent;


import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

import introai.pathfindingrobot.environment.Tile;
import introai.pathfindingrobot.environment.TileStatus;
import introai.pathfindingrobot.environment.Action;
import introai.pathfindingrobot.environment.Environment;
import introai.pathfindingrobot.environment.Position;

/**
	Represents an intelligent agent moving through a particular room.	
	The robot only has two sensors - the ability to retrieve the 
	the status of all its neighboring tiles, including itself, and the
	ability to retrieve to location of the TARGET tile.
	
	Your task is to modify the getAction method below so that it reaches
	TARGET with a minimal number of steps.
*/

public class Robot {
	private Environment env;
	
	/** Initializes a Robot on a specific tile in the environment. */
	public Robot (Environment env) { this.env = env; }
	
	/**
    Grid-World Target Pathfinder - Modify the getAction method below in order to simulate
    the passage of a single time-step. At each time-step, the Robot decides
    which tile to move to.
    
    Your task for this pathfinding project is to modify the method below such that
    the Robot agent is able to reach the TARGET tile on a given Environment. 
    5 out of the 10 graded test cases, with explanations on how to create new
    Environments, are available under the test package.
    
    This method should return a single Action from the Action class.
    	- Action.DO_NOTHING
    	- Action.MOVE_UP
    	- Action.MOVE_DOWN
    	- Action.MOVE_LEFT
    	- Action.MOVE_RIGHT
	 */

	/**
		The implementation uses the A* search algorithm to find the shortest path from 
		the current position to the target position The pseudo code and approach for A* was adapted from Amit Patel’s 
		“Introduction to the A* Algorithm” at Red Blob Games
		1) I used a priority queue to store the potential next node and allows us
		to easily determine what the best next move is based on  the path cost so far 
		and a heuristic estimate 
		2)For the heuristic estimate I used the Manhattan distance between the current position and 
		the target
		3)Every time we explore a neighboring tile is used, we track the came_From and cost to reach
		the target in the variable cost_so_far
		4)Finally when the path is found, we backtrack 
		5)If there is not valid path to the target from the current node then we do nothing 
	 */
	public Action getAction () {
		// This example code demonstrates the available methods and actions,
		// such as retrieving its senses (neighbor positions), getting the status of
		// those tiles, and returning the different available Actions
		Position selfPos = env.getRobotPosition(this);
		// For this problem set, the Environment class allows for complete
		// observability. You are able to find all neighbor positions for 
		// any given Position object by passing a Position object to
		// getNeighborPositions
		
		// The Environment now has a getTarget() method which will return
		// the Position of the Target node.
		Position targetPos = env.getTarget();
		
		// The Position class has also been updated to include an equals method
		if (selfPos.equals(targetPos)) {
			return Action.DO_NOTHING;
		} 
		// the Frontier Priority queue for the A* algorithm
		 PriorityQueue<Node> frontier = new PriorityQueue<>(Comparator.comparingInt(n -> n.priority));
	     frontier.add(new Node(selfPos, 0));
	     
	     //track the path(the previous nodes) & the cost 
	     Map<Position, Position> came_From = new HashMap<>();
	     came_From.put(selfPos, null);
	     Map<Position, Integer> cost_so_far = new HashMap<>();
	     cost_so_far.put(selfPos, 0);
	     
	     //get the titles in the environment 
	     Map<Position, Tile> positions = env.getTiles();
	     
	     //A* search loop 
	     while (!frontier.isEmpty()) {
	            Node current = frontier.poll();

	            //stop if the robot reached the target
	            if (current.pos.equals(targetPos)) {
	                break;
	            }
	            
	            // Get neighboring positions
	            Map<String, Position> neighbors = env.getNeighborPositions(current.pos);
	            for (Position next : neighbors.values()) {
	                if (next == null) continue; 

	                // Check if tile is a wall
	                Tile tile = positions.get(next);
	                if (tile == null || tile.getStatus()== TileStatus.IMPASSABLE) continue;

	                int newCost = cost_so_far.get(current.pos) + 1;

	                // If this path is better OR the neighbor hasn't been visited yet
	                if (!cost_so_far.containsKey(next) || newCost < cost_so_far.get(next)) {
	                	cost_so_far.put(next, newCost);
	                    int priority = newCost + heuristic(next, targetPos);
	                    frontier.add(new Node(next, priority));
	                    came_From.put(next, current.pos);
	                }
	                
	            }
	        }
	     
	     //no path available to go to then we do nothing 
	     if (!came_From.containsKey(targetPos)) {
	            return Action.DO_NOTHING;
	        }
	     
	     //backtrace to create the path from starting node to target node 
	     Position step = targetPos;
	        while (came_From.get(step) != null && !came_From.get(step).equals(selfPos)) {
	            step = came_From.get(step);
	        }
	        
	    return getActionFromPositions(selfPos, step);
	}
	
	//use Manhatta distnace for the heuristics for the A* Algorithm 
	private int heuristic(Position a, Position b) {
        return Math.abs(a.getCol() - b.getCol()) + Math.abs(a.getRow() - b.getRow());
    }
	
	 /** Node class for A* Algorithm ß*/
    private static class Node {
        Position pos;
        int priority;

        Node(Position pos, int priority) {
            this.pos = pos;
            this.priority = priority;
        }
    }
    
    
    /** determine the direction of the robot movement based on next step*/
    private Action getActionFromPositions(Position current, Position next) {
        if (next.getCol() == current.getCol() && next.getRow() == current.getRow() - 1) {
            return Action.MOVE_UP;
        } else if (next.getCol() == current.getCol() && next.getRow() == current.getRow() + 1) {
            return Action.MOVE_DOWN;
        } else if (next.getCol() == current.getCol() - 1 && next.getRow() == current.getRow()) {
            return Action.MOVE_LEFT;
        } else if (next.getCol() == current.getCol() + 1 && next.getRow() == current.getRow()) {
            return Action.MOVE_RIGHT;
        }
        return Action.DO_NOTHING; 
    }
}