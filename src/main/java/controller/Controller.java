package controller;

/**
 * Interface describing the Controller of the application.
 */
public interface Controller {

    /**
     * Loads the simulation taking parameters from {@link ViewParameters} and *Data
     * classes.
     */
    void loadSimulation();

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
