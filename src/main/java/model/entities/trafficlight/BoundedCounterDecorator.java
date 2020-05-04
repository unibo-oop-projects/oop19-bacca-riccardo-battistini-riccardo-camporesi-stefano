package model.entities.trafficlight;

/**
 * Decorator for the bounded counter that allows new functionalities to be created.
 */
public abstract class BoundedCounterDecorator implements BoundedCounter {

    private BoundedCounter boundedCounterDecorated;

    /**
     * 
     * @param boundedCounterDecorated the wrapped boundedCounter
     */
    public BoundedCounterDecorator(final BoundedCounter boundedCounterDecorated) {
        this.boundedCounterDecorated = boundedCounterDecorated;
    }

    /** 
     * 
     * @return the boundedDecoratedCounter 
     */
    public BoundedCounter getBoundedDecoratedCounter() {
        return boundedCounterDecorated;
    }
}
