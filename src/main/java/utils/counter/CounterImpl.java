package utils.counter;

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
    @Override
    public void increment() {
        this.current++;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void reset() {
        this.current = start;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getValue() {
        return this.current;
    }
}
