package model.entities.trafficlight;

/**
 * A simple counter.
 */
public class CounterImpl implements Counter {

    private int current;
    private int start;

    /**
     * @param start the beginning step of the counter
     */
    public CounterImpl(final int start) {
        this.current = start;
    }

    /**
     * {@inheritDoc}
     */
    public void increment() {
        this.current++;
    }

    /**
     * {@inheritDoc}
     */
    public void reset() {
        this.current = start;
    }

    /**
     * {@inheritDoc}
     */
    public int getValue() {
        return this.current;
    }
}
