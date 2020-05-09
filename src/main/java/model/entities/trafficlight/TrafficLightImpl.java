package model.entities.trafficlight;

import org.apache.commons.lang3.tuple.Pair;

import constraints.DirOfMovement;
import model.environment.Point;
import utils.counter.BoundedCounterImpl;
import utils.counter.CounterImpl;
import utils.counter.PhasedCounter;
import utils.counter.PhasedCounterImpl;

import static constraints.TrafficLightConstraints.*;


import java.util.List;

/**
 *
 */
public final class TrafficLightImpl implements TrafficLight {


    private final PhasedCounter<Phase> timer;
    private Phase phase;
    private Point position;
    private DirOfMovement sense;

    private TrafficLightImpl(final PhasedCounter<Phase> timer, final Point position, final DirOfMovement sense, final Phase phase) {
        this.phase = phase;
        this.position = position;
        this.sense = sense;
        this.timer = timer;
    }

    /**
     * Static factory to initialize the phases of the trafficLight in the
     * order in which they should succeed according to the constraints of the model.
     * @param position
     * @param sense
     * @param phase
     * @return a new {@link TrafficLight} which starting phase is Red.
     */
    public static TrafficLightImpl createTrafficLight(final Point position, final DirOfMovement sense, final Phase phase) {
        List<Pair<Phase, Integer>> phases =  List.of(
            Pair.of(Phase.GREEN, GREEN_DEFAULT_DURATION),
            Pair.of(Phase.YELLOW, YELLOW_DEFAULT_DURATION), 
            Pair.of(Phase.RED, RED_DEFAULT_DURATION));

        return new TrafficLightImpl(new PhasedCounterImpl<Phase>(phases, new BoundedCounterImpl(GREEN_DEFAULT_DURATION, new CounterImpl(0))), position, sense, phase);
    }

    /**
     *  {@inheritDoc}
     */
    @Override
    public Phase getStatus() {
        return this.phase;
    }

    /**
     *  {@inheritDoc}
     */
    @Override
    public void updateStatus() {
        timer.increment();
        if (timer.getCurrentPhase() != phase) {
            setStatus();
        }
    }

    private void setStatus() {

        switch (timer.getCurrentPhase()) {

            case GREEN:
                this.phase = Phase.YELLOW;
                break;
            case YELLOW:
                this.phase = Phase.RED;
                break;
            case RED:
                this.phase = Phase.GREEN;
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
