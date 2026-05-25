package introai.connectfour.agent;

import introai.connectfour.environment.Environment;

public class StudentRobot extends Robot {

	public StudentRobot(Environment env) {
		super(env);
	}

	/**
	 * Connect Four Agent - For this project you will design an agent that can play Connect Four. 
	 * The goal of Connect Four is to "connect" four (4) markers of the same color (role) 
	 * horizontally, vertically, or diagonally. In this exercise your getAction method should 
	 * return an integer between 0 and 6 (inclusive), representing the column you would like to 
	 * "drop" your marker. Unlike previous projects, in this environment, you will be alternating 
	 * turns with another agent.
	 * 
	 * There are multiple example agents in the examples package.
	 * Each example agent provides a brief explanation on its decision process, as well as demonstrations
	 * on how to use the various methods from Environment. To evaluate this agent, it can
	 * play against RandomRobot, VerticalRobot, and HorizontalRobot 70% of the time as both the
	 * YELLOW and RED player. This is distributed across the first six (6) test cases. 	 * 
	 * While Simple Reflex or Model-based agent may be able to succeed, consider exploring the Minimax
	 * search algorithm to maximize your chances of winning. While the first two will be easier, you may
	 * want to place priority on moves that prevent the adversary from winning.
	 */
	
	/**
	 * Starter implementation: always select the leftmost column.
	 */
	@Override
	public int getAction() {
		return 0;
	}

}
