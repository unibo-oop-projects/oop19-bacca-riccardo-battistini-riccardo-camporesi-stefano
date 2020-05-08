package utils.counter;

import java.util.List;

import org.apache.commons.lang3.tuple.Pair;

import utils.Log;

/**
 * An object which represents a phased counter.
 * 
 * It supports a fixed number of phases.
 * Each phase has a duration identified by an integer and can be identified ideally 
 * by a string, integer or enumeration. 
 * At the end of each phase the counter resets itself.
 * The duration of each phase can be changed dynamically.
 * The counter transitions to each phase sequentially and always with the same order.
 *
 * @param <T> represents the type of the Phase
 */
public class PhasedCounterImpl<T> implements PhasedCounter<T> {

    private final List<Pair<T, Integer>> phases;
    private Pair<T, Integer> currentPhase;
    private final BoundedCounter boundedCounter;
    private int phaseIndex;

    /**
     * 
     * @param phases s
     * @param boundedCounter s
     */
    public PhasedCounterImpl(final List<Pair<T, Integer>> phases, final BoundedCounter boundedCounter) {
        this.boundedCounter = boundedCounter;
        this.phases = phases;
        phaseIndex = 0;
        this.currentPhase = phases.get(phaseIndex);
    }

   /**
    * {@inheritDoc}
    */
    public void changePhaseDuration(final T phase, final int newDuration) {
        if (!phases.contains(phase)) {
            Log.getConsoleLogger().error("the phase {} does not exists!", phase, new IllegalArgumentException());
        }

        for (Pair<T, Integer> p : phases) {
            if (p.getKey().equals(phase)) {
                final int index = phases.indexOf(p.getKey());
                phases.remove(index);
                phases.add(index, Pair.of(phase, newDuration));
            }
        }

    }

    /**
     * {@inheritDoc}
     */
    public T getCurrentPhase() {
        return currentPhase.getKey();
    }

   /**
     * {@inheritDoc} 
     */
    @Override
    public void increment() {
        if (boundedCounter.isOver()) {
            reset();
        }
        boundedCounter.increment();
    }

    /**
     * {@inheritDoc} 
     */
    @Override
    public int getValue() {
        return boundedCounter.getValue();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void reset() {
        phaseIndex++;
        if (phaseIndex >= phases.size()) {
            phaseIndex = 0;
        }
        currentPhase = phases.get(phaseIndex);
        boundedCounter.reset(phases.get(phaseIndex)
                                   .getValue());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean isOver() {
        return boundedCounter.isOver();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void reset(final int upperBound) {
        boundedCounter.reset(upperBound);
    }

}

