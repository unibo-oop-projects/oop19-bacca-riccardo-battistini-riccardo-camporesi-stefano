package controller;

import model.Scenario;

/**
 * Interface describing the Controller of the application.
 */
public interface Controller {

    /**
     * Loads the simulation from the given scenario and executes a set of initialisation tasks.
     * @param scenario the scenario that should be loaded
     */
    void loadSimulation(Scenario scenario);

    /**
     * Starts the simulation, thus beginning tasks' submission.
     */
    void startSimulation();

    /**
     * Pauses the simulation, halting the submission of tasks. 
     */
    void pauseSimulation();

    /**
     * Stops the loop and performs the shutdown of the executor. 
     */
    void stopSimulation();

}
