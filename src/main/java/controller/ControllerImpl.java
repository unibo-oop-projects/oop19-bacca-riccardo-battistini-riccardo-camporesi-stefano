package controller;

import model.Scenario;
import view.View;

/**
 * Concrete implementation of the Controller.
 */
public class ControllerImpl implements Controller {

    private final Scenario scenario;
    private final SimulationLoop simLoop;

    public ControllerImpl(final View view, final Scenario scenario) {
        this.scenario = scenario;
        this.simLoop = SimulationLoopThread.createMainLoop(view, scenario);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void loadSimulation(final Scenario scenario) {
        this.scenario.createEntities();
        this.scenario.createRulesDatabase();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void startSimulation() {
        simLoop.startLoop();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void pauseSimulation() {
        simLoop.pauseLoop();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void stopSimulation() {
        simLoop.stopLoop();
    }

}
