package controller;

import controller.engine.SimulationLoop;
import controller.engine.SimulationLoopThread;
import model.Scenario;
import view.View;

/**
 * Concrete implementation of the Controller.
 */
public class ControllerImpl implements Controller {

    private final Scenario scenario;
    private final View view;
    private final SimulationLoop simLoop;

    public ControllerImpl(final View view, final Scenario scenario) {
        this.scenario = scenario;
        this.view = view;
        this.simLoop = SimulationLoopThread.createMainLoop(view, scenario);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void loadSimulation() {
        this.scenario.createEntities();
        this.scenario.createRulesDatabase();
        this.view.loadBackground(scenario.getGrid());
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
