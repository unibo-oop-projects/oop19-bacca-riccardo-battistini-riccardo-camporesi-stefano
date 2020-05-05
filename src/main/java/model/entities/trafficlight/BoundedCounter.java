package model.entities.trafficlight;

/**
 * Interface representing a counter with an upper bound.
 */
public interface BoundedCounter extends Counter {

    /**
     * @return whether the upper bound has been reached.
     */
    boolean isOver();

    /**
     * This reset variant allows to reinitialize the counter 
     * with the given upper bound.
     * @param upperBound the new upper bound of the counter
     */
    void reset(int upperBound);

}
