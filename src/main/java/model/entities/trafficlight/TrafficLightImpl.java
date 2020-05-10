package model.entities.trafficlight;

import java.util.LinkedList;
import java.util.Queue;

import constraints.DirOfMovement;
import model.environment.Point;

/**
 *
 */
public final class TrafficLightImpl implements TrafficLight {

    private Queue<Phase> phases;
    private Point position;
    private DirOfMovement sense;
    private Phase currentPhase;

    private TrafficLightImpl(final Point position, final DirOfMovement sense, final Phase startingPhase) {
        this.phases = new LinkedList<>();
        this.position = position;
        this.sense = sense;
        initializeQueue(startingPhase);
        this.updateQueue();
    }

    /**
     * Static factory to initialize the phases of the trafficLight in the
     * order in which they should succeed according to the constraints of the model.
     * @param position
     * @param sense
     * @param startingPhase
     * @return a new {@link TrafficLight} which starting phase is Green.
     */
    public static TrafficLightImpl createTrafficLight(final Point position, final DirOfMovement sense, final Phase startingPhase) {
        return new TrafficLightImpl(position, sense, startingPhase);
    }

    /**
     *  {@inheritDoc}
     */
    @Override
    public Phase getStatus() {
        return currentPhase;
    }

    private void initializeQueue(final Phase startingPhase) {
        Phase other = startingPhase.equals(Phase.RED) ? Phase.GREEN : Phase.RED;
        phases.add(startingPhase);
        phases.add(Phase.YELLOW);
        phases.add(other);
        phases.add(Phase.YELLOW);
    }

    private void updateQueue() {
        currentPhase = phases.poll();
        phases.add(currentPhase);
    }

    /**
     * switch the status of the traffic light following the sequence GREEN-YELLOW-RED.
     */
    @Override
    public void updatePhase() {
        this.updateQueue();
    }

    @Override
    public Point getPosition() {
        return this.position;
    }

    @Override
    public void setPosition(final Point position) {
        this.position = position;
    }

    /**
     * @return the sense
     */
    @Override
    public DirOfMovement getSense() {
        return sense;
    }

    /**
     * @param sense the sense to set
     */
    @Override
    public void setSense(final DirOfMovement sense) {
        this.sense = sense;
    }

}
