package model.entities.trafficlight;

import java.util.List;

import org.apache.commons.lang3.tuple.Pair;

import utils.Log;

/**
 * An object which represents a phased counter.
 * 
 * It decorates {@link Counter} and supports a fixed number of phases.
 * Each phase has a duration identified by an integer and can be identified ideally 
 * by a string, integer or enum. 
 * At the end of each phase the counter resets itself.
 * The duration of each phase can be changed dynamically.
 * The counter transitions to each phase sequentially and always with the same order.
 *
 * @param <T> represents the type of the Phase
 */
public class PhasedCounter<T> extends BoundedCounterDecorator {

    private List<Pair<T, Integer>> phases;
    private Pair<T, Integer> currentPhase;
    private BoundedCounter boundedCounter;
    private int phaseIndex;

    /**
     * 
     * @param phases s
     * @param boundedCounter s
     */
    protected PhasedCounter(final List<Pair<T, Integer>> phases, final BoundedCounter boundedCounter) {
        super(boundedCounter);
        this.boundedCounter = boundedCounter;
        this.phases = phases;
        phaseIndex = 0;
        this.currentPhase = phases.get(phaseIndex);
    }

    /**
     * Allows to change the duration of the phase associated with the object given.
     * @param phase the phase whose duration should be changed 
     * @param newDuration the new duration of the specified phase
     * @throws IllegalArgumentException if the given object is not registered among the current phases.
     */
    public void changePhaseDuration(final T phase, final int newDuration) {
        if (!phases.contains(phase)) {
            Log.getConsoleLogger().error("the phase {} does not exists!", phase, new IllegalArgumentException());
        }

        int index = phases.indexOf(phase);
        phases.remove(index);
        phases.add(index, Pair.of(phase, newDuration));
    }

    /**
     * Tells in which phase is the counter.
     * @return an object representing the current phase
     */
    public T getCurrentPhase() {
        return currentPhase.getKey();
    }

    /**
     * 
     * @return s
     */
    public BoundedCounter getBoundedCounter() {
        return boundedCounter;
    }

   /**
     * {@inheritDoc} 
     */
    @Override
    public void increment() {
        if (getBoundedCounter().isOver()) {
            reset();
        }
        getBoundedCounter().increment();
    }

    /**
     * {@inheritDoc} 
     */
    @Override
    public int getValue() {
        return getBoundedCounter().getValue();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void reset() {
        getBoundedCounter().reset(phases.get(phaseIndex)
                                   .getValue());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean isOver() {
        return getBoundedCounter().isOver();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void reset(final int upperBound) {
        getBoundedCounter().reset(upperBound);
    }

}
