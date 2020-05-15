package model.entities.trafficlight;

public interface TrafficLightSubject {

    /**
     * To register a new observer to the specified subject.
     * 
     * @param obj
     */
    void attach(TrafficLightObserver obj);

    /**
     * To unregister an observer from this subject.
     * 
     * @param obj
     */
    void detach(TrafficLightObserver obj);

    /**
     * To notify observers that their state should be updated.
     */
    void notifyObservers();

}
