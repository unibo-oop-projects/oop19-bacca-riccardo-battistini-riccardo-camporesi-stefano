package model.entities.trafficlight;

import org.apache.commons.lang3.tuple.Pair;

import constraints.DirOfMovement;
import model.environment.Point;
import utils.Log;
import utils.counter.BoundedCounterImpl;
import utils.counter.CounterImpl;
import utils.counter.PhasedCounter;
import utils.counter.PhasedCounterImpl;

import static constraints.TrafficLightConstraints.GREEN_DEFAULT_DURATION;
import static constraints.TrafficLightConstraints.RED_DEFAULT_DURATION;
import static constraints.TrafficLightConstraints.YELLOW_DEFAULT_DURATION;

import java.util.List;
import java.util.function.Supplier;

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
     * @param startingPhase
     * @return a new {@link TrafficLight} which starting phase is Green.
     */
    public static TrafficLightImpl createTrafficLight(final Point position, final DirOfMovement sense, final Status startingPhase) {
        final List<Pair<Status, Integer>> phases =  List.of(
            Pair.of(Status.GREEN, GREEN_DEFAULT_DURATION),
            Pair.of(Status.YELLOW, YELLOW_DEFAULT_DURATION), 
            Pair.of(Status.RED, RED_DEFAULT_DURATION));
        TrafficLight trLight = new TrafficLightImpl(new PhasedCounterImpl<Status>(phases,
                new BoundedCounterImpl(GREEN_DEFAULT_DURATION, new CounterImpl(0))), position, sense);
        trLight.updateStatus();
        int phaseDuration;
        switch (startingPhase) {
            case GREEN:
                phaseDuration = GREEN_DEFAULT_DURATION;
                break;
            case YELLOW:
                phaseDuration = YELLOW_DEFAULT_DURATION;
                break;
            case RED:
                phaseDuration = RED_DEFAULT_DURATION;
                break;
            default:
                Log.getConsoleLogger().info("No valid phase found, switching to GREEN starting phase");
                phaseDuration = GREEN_DEFAULT_DURATION;
        }

        return new TrafficLightImpl(new PhasedCounterImpl<Status>(phases, new BoundedCounterImpl(phaseDuration, new CounterImpl(0))), position, sense);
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

    @Override
    public String toString() {
        return "TrafficLightImpl [timer=" + timer + ", status=" + status + ", position=" + position + ", sense=" + sense
                + "]";
    }

}
