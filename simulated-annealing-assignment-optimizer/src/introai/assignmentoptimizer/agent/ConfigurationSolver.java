package introai.assignmentoptimizer.agent;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import introai.assignmentoptimizer.environment.Environment;

/**
	Represents a linear assignment problem where N workers must be assigned
	to N tasks. Each worker/task combination is further associated with some
	value. The goal of this task is the produce an optimal configuration that
	maximizes (or minimizes) the sum of the assigned worker/task values.
*/

public class ConfigurationSolver {
	private Environment env;
	private int[] configuration;
	private int[] bestConfiguration;
	private Random rand;
	
	//neccessary parameter for simulated annealing 
	private double temperature = 100.0;  // starting temperature
    private double coolingRate = 0.99;   // decrease factor
    private double minTemperature = 0.01;
	
	/** Initializes a Configuration Solver for a specific environment. */
	public ConfigurationSolver (Environment env) { 
		this.env = env;
		this.configuration = new int[this.env.getNumWorkers()];
		// Initializing by assigning work to an arbitrary task
		for(int i = 0; i < this.configuration.length; i++) {
			this.configuration[i] = i;
		}
		// Need to clone because of how Java handles assigning arrays
		// as values (relative referencing). Recall this is similar to
		// Java arrays are reference values, so cloning keeps the saved best configuration independent.configuration changes.
		// Cloning the array resolves this issue.
		this.bestConfiguration = this.configuration.clone();
		this.rand = new Random();
	}
	
	/**
    	Assignment Optimizer - This project explores search
    	methods for optimal configurations. In this exercise, you are given
    	a linear assignment problem, where you must determine the appropriate
    	configuration assignments for persons to tasks. Specifically, you are
    	seeking to MAXIMIZE the fitness score of this configuration. While brute
    	forcing your search will provide you with the optimal solution, you run
    	into the issue that there are N! possible permutations, which can increase
    	your search space as N increases. Instead, utilize one of the search methods
    	presented in class to tackle this problem.
    	
    	For the updateSearch(), design an algorithm that will iterate through an
    	iterative optimization algorithm, updating the current configuration as it
    	traverses its search space. The updateSearch() method should also return this
    	configuration back to the environment. For example, in an N=5 problem space, 
    	updateSearch() may return {4,1,2,3,0}, where Worker #4 is assigned Task #3.
    	
    	NOTE - simply doing random search, while it "will" work, is not permitted. If we
    	see you implementation is just random search, you will receive a -40% penalty to
    	your submission. Instead, think about the meta-heuristics presented in class, which
    	use "controlled" randomization.
	 */

	/**
		For the updateSearch method, I picked the simulated annealing metaheuristic approach.
		1)This method first has a stop condition if the temperature parameter is 
		cool enough so we "settle."
		2)Next, I start with the current configuration of workers to tasks. Then I create 
		a new configuration by cloning the current array and swapping two random task 
		assignments.
		3)Then I evaluate the fitness of the new configuration and compare it to the 
		current configuration.
		5) a) If the candidate is better (higher E value), accept the new configuration.
		   b) If the candidate is worse, then we might accept it. The probability of 
		   accepting the new candidate depends on the difference in the fitness values of t
		   he two configurations and the current temperature value. The probability is exp(E/T).
		6)Then we gradually reduce the temperature with each iteration. When the temperature is
		 high, there is more exploration (so we can accept worse moves), but when we start 
		 lowering the temperature there is less exploration.
		7)The method also keeps track of the best configuration.
	 */
	public int[] updateSearch () {
		//stop condition if the temperature parameter for the simulated annealing is completely cool 
		if(temperature < minTemperature) {
			return this.configuration;
		}
		
		//pick a random neighbor and swap their positions 
		//creates reference to array in cases we don't accept the configuration
		int[] candidate = this.configuration.clone();
		int x = rand.nextInt(candidate.length);
        int y = rand.nextInt(candidate.length);
        //ensure two different elements are swapped
        while (x == y) { 
            y = rand.nextInt(candidate.length);
            
        }
        int tmp = candidate[x];
        candidate[x] = candidate[y];
        candidate[y] = tmp;
        
        //evaluate the new configuration
        int currentScore = env.calcScore(this.configuration);
        int candidateScore = env.calcScore(candidate);
        int E = candidateScore - currentScore;
        
        //logic to determine if we accept the configuration 
        if (E > 0) {
            this.configuration = candidate;
        } else {
            double prob = Math.exp(E/ temperature);
            if (rand.nextDouble() < prob) {
                this.configuration = candidate;
            }
        }
        
        //store the best configuration 
        if (env.calcScore(this.configuration) > env.calcScore(bestConfiguration)) {
            this.bestConfiguration = this.configuration.clone();
        }
        
        //decrease the temperature by the cooling rate slowly 
        temperature *= coolingRate;
        
        return this.configuration;
	}
	
	/**
	 * In addition to updateSearch, you should also track you BEST OBSERVED CONFIGURATION.
	 * While your search may move to worse configurations (since that's what the algorithm
	 * needs to do), getBestConfiguration will return the best observed configuration by your
	 * agent.
	 * You do not need to change this method. Update bestConfiguration in updateSearch.
	*/
	public int[] getBestConfiguration() {
		return this.bestConfiguration;
	}
	
}