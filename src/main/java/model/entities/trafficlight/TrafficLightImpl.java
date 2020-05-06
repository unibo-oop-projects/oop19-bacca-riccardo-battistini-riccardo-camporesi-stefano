package model.entities.trafficlight;

import org.apache.commons.lang3.tuple.Pair;

import constraints.DirOfMovement;
import model.environment.Point;
import utils.counter.BoundedCounterImpl;
import utils.counter.CounterImpl;
import utils.counter.PhasedCounterImpl;

import static constraints.TrafficLightConstraints.*;


import java.util.List;

/**
 *
 */
public final class TrafficLightImpl implements TrafficLight {

    private final PhasedCounterImpl<Status> timer;
    private Status status;
    private Point position;
    private DirOfMovement sense;

    private TrafficLightImpl(final PhasedCounterImpl<Status> timer, final Point position, final DirOfMovement sense) {
        this.status = Status.GREEN;
        this.position = position;
        this.sense = sense;
        this.timer = timer;
    }

    /**
     * Static factory to initialize the phases of the trafficLight in the
     * order in which they should succeed according to the constraints of the model.
     * @param position
     * @param sense
     * @return a new {@link TrafficLight} which starting phase is Red.
     */
    public static TrafficLightImpl createTrafficLight(final Point position, final DirOfMovement sense) {
        List<Pair<Status, Integer>> phases =  List.of(
            Pair.of(Status.GREEN, GREEN_DEFAULT_DURATION),
            Pair.of(Status.YELLOW, YELLOW_DEFAULT_DURATION), 
            Pair.of(Status.RED, RED_DEFAULT_DURATION));

        return new TrafficLightImpl(new PhasedCounterImpl<Status>(phases, new BoundedCounterImpl(GREEN_DEFAULT_DURATION, new CounterImpl(0))), position, sense);
    }

    /**
     *  {@inheritDoc}
     */
    @Override
    public Status getStatus() {
        return this.status;
    }

    /**
     *  {@inheritDoc}
     */
    @Override
    public void updateStatus() {
        timer.increment();
        if (timer.getCurrentPhase() != status) {
            setStatus();
        }
    }

    private void setStatus() {

        switch (timer.getCurrentPhase()) {

            case GREEN:
                this.status = Status.YELLOW;
                break;
            case YELLOW:
                this.status = Status.RED;
                break;
            case RED:
                this.status = Status.GREEN;
                break;
            default:
                break;
        }
    }

    public Point getPosition() {
        return this.position;
    }


    public void setPosition(final Point position) {
        this.position = position;
    }

    /**
     * @return the sense
     */
    public DirOfMovement getSense() {
        return sense;
    }

    /**
     * @param sense the sense to set
     */
    public void setSense(final DirOfMovement sense) {
        this.sense = sense;
    }

}
