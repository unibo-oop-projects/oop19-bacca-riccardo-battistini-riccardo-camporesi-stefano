package view.rendering;

/**
 * Interface that states how should be displayed entities in the simulation tab.
 */
public interface SimulationViewStrategy {

    /**
     * Creates a background image based on the scenario parameters.
     */
    void createBackground();

    /**
     * Draws the background on the canvas. 
     */
    void renderBackground();

    /**
     * Creates a set of frames with the updated position of each vehicle 
     * and the updated HUD of traffic lights.
     */
    void composeFrame();

    /**
     * Updates the canvas with the next frame.
     */
    void renderCanvas();
}
