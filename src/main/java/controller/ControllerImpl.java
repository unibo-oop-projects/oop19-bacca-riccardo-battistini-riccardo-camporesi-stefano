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
    private final ParametersHolder paramHolder;

    public ControllerImpl(final View view, final Scenario scenario) {
        this.scenario = scenario;
        this.view = view;
        this.simLoop = SimulationLoopThread.createMainLoop(view, scenario);
        this.paramHolder = new ParametersHolder(view.getParameters());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void loadSimulation() {
        this.scenario.setInfo(paramHolder.getScenarioData());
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
