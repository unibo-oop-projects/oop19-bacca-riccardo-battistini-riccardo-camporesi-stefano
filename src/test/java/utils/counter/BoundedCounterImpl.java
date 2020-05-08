package utils.counter;

import utils.Log;

/**
 * A counter that throws an exception whenever reaches its upper bound.
 * Due to the overloading of the method reset it can be reinitialized 
 * to the same upper bound or a new upper bound can be set.
 */
public class BoundedCounterImpl implements BoundedCounter {

    private int upperBound;
    private final Counter counter;
    private boolean boundReached;

    /**
     * @param upperBound the maximum number the counter will reach before resetting itself
     * @param counter the counter to be reused
     */
    public BoundedCounterImpl(final int upperBound, final Counter counter) {
        this.upperBound = upperBound;
        this.counter = counter;
        boundReached = false;
    }

    /**
     * Increments the value maintained by the counter.
     * @throws IllegalAccessError if the counter has reached its upper bound
     */
    @Override
    public void increment() {
        if (boundReached) {
            Log.getConsoleLogger().error("this boundedCounter has reached its limit", new IllegalAccessError()); 
        }

        if (counter.getValue() < upperBound) {
            counter.increment();
        } else if (!boundReached) {
            boundReached = true;
        }
    }

    /**
     * Reinitialize the counter with the given upper bound.
     * @param upperBound the new upper bound of the counter
     */
    @Override
    public void reset(final int upperBound) {
        this.upperBound = upperBound;
        boundReached = false;
        counter.reset();
    }

    /**
     * @return if the counter reached its upper bound
     */
    @Override
    public boolean isOver() {
        return boundReached;
    }

    /**
     * Reinitialize the counter with the same upper bound.
     */
    @Override
    public void reset() {
        boundReached = false;
        counter.reset();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getValue() {
        return counter.getValue();
    }

}
