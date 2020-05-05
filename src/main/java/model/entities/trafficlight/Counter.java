package model.entities.trafficlight;

/**
 * Interface representing a simple counter.
 */
public interface Counter {

    /**
     * Increments the value maintained by the counter.
     */
    void increment();

    /**
     * @return the current value of the counter
     */
    int getValue();

    /**
     * Resets the value maintained by the counter.
     */
    void reset();

}
