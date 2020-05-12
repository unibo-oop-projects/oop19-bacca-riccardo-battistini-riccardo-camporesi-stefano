package controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import controller.engine.SimulationLoop;
import controller.engine.SimulationLoopThread;
import model.Scenario;
import view.View;
import view.ViewImpl;

/**
 * Concrete implementation of the Controller.
 */
public class ControllerImpl implements Controller {

    private static final Logger LOGGER = LoggerFactory.getLogger(ControllerImpl.class);
    private final Scenario scenario;
    private final View view;
    private final SimulationLoop simLoop;
    private ParametersHolder paramHolder;
    private boolean simStarted;

    public ControllerImpl(final View view, final Scenario scenario) {
        this.scenario = scenario;
        this.view = view;
        this.simLoop = SimulationLoopThread.createMainLoop(view, scenario);
        simStarted = false;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void loadSimulation() {
        this.paramHolder = new ParametersHolder(view.getParameters());
        this.paramHolder.createScenario();
        this.scenario.setInfo(paramHolder.getScenarioData());
        this.scenario.createRulesDatabase();
        this.scenario.createEntities();
        this.view.loadBackground(scenario.getGrid());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void startSimulation() {
        if (!simStarted) {
            simStarted = true;
            LOGGER.info("avvio simulazione");
            simLoop.startLoop();
        }
       LOGGER.info("simulazione riavviata");
       simLoop.resumeLoop();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void pauseSimulation() {
        LOGGER.info("simulazione messa in pausa");
        simLoop.pauseLoop();
    }

}
