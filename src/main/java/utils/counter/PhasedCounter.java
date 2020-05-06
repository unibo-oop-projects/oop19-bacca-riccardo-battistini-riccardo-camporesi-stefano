package utils.counter;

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
public interface PhasedCounter<T> extends BoundedCounter {

    /**
     * Allows to change the duration of the phase associated with the object given.
     * @param phase the phase whose duration should be changed 
     * @param newDuration the new duration of the specified phase
     * @throws IllegalArgumentException if the given object is not registered among the current phases.
     */
    void changePhaseDuration(T phase, int newDuration);

    /**
     * Tells in which phase is the counter.
     * @return an object representing the current phase
     */
    T getCurrentPhase();

}
