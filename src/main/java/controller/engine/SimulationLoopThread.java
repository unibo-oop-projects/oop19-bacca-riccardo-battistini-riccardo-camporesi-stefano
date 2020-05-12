package controller.engine;

import model.Scenario;
import model.ScenarioStatus;
import view.View;

import static view.utils.ViewConstraints.MAX_UPDATE_BOUND;
import static view.utils.ViewConstraints.MS_BETWEEN_FRAMES;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import controller.ControllerImpl;

import static view.utils.ViewConstraints.MSEC_TO_SEC;

public final class SimulationLoopThread extends Thread implements SimulationLoop {

    private static final Logger LOGGER = LoggerFactory.getLogger(SimulationLoopThread.class);
    private final View view;
    private final Scenario scenario;
    private volatile boolean paused;
    private volatile boolean stopped;

    private SimulationLoopThread(final View view, final Scenario scenario) {
        this.view = view;
        this.scenario = scenario;
        paused = false;
        stopped = false;
    }

    /**
     * Static factory to create the simulation loop, cannot be instantiated outside
     * package controller.
     * 
     * @param view     the view of the application
     * @param scenario the current loaded scenario
     * @return the new thread that performs the loop
     */
    public static SimulationLoopThread createMainLoop(final View view, final Scenario scenario) {
        final SimulationLoopThread simLoop = new SimulationLoopThread(view, scenario);
        simLoop.setName("SimulationLoop");
        simLoop.setDaemon(true);
        return simLoop;
    }

    private void updateSimulation(final double deltaTime) {
        this.scenario.update(deltaTime);
    }

    private void render() {
        this.view.render(scenario.getVehicles(), scenario.getTrafficLights());
    }

    private void waitForNextFrame(final long current) {
        final long dt = System.currentTimeMillis() - current;
        if (dt < MS_BETWEEN_FRAMES) {
            try {
                Thread.sleep(MS_BETWEEN_FRAMES - dt);
            } catch (InterruptedException ex) {
            }
        }
    }

    private void initLoop() {
        this.updateSimulation(0);
        this.render();
    }

    private synchronized void handlePauseState() {
        while (this.paused) {
            try {
                this.wait();
            } catch (InterruptedException e) {
            }
        }
    }

    @Override
    public void run() {
        this.initLoop();
        long lastTime = System.currentTimeMillis();
        while (!this.stopped) {
            if (this.paused) {
                this.handlePauseState();
                lastTime = System.currentTimeMillis() - MS_BETWEEN_FRAMES;
            }
            final long current = System.currentTimeMillis();
            this.updateSimulation(Math.min((current - lastTime) * MSEC_TO_SEC, MAX_UPDATE_BOUND));
            LOGGER.info("simulazione aggiornata");
            this.render();
            LOGGER.info("video aggiornato");
            this.waitForNextFrame(current);
            lastTime = current;
        }
    }

    @Override
    public synchronized void pauseLoop() {
        LOGGER.info("simulazione messa in pausa");
        this.paused = true;
        scenario.setStatus(ScenarioStatus.STOPPED);
    }

    @Override
    public synchronized void resumeLoop() {
        this.paused = false;
        scenario.setStatus(ScenarioStatus.RUNNING);
        this.notifyAll();
    }

    @Override
    public synchronized void startLoop() {
        scenario.setStatus(ScenarioStatus.RUNNING);
        this.start();
    }

}
