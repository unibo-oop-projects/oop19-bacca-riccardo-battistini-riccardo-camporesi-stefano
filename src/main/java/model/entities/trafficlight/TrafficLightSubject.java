package model.entities.trafficlight;

public interface TrafficLightSubject {

    /**
     * To register new observer to the specified Subject.
     * 
     * @param obj
     */
    void attach(TrafficLightObserver obj);

    /**
     * To unregister an observer from this Subject.
     * 
     * @param obj
     */
    void detach(TrafficLightObserver obj);

    /**
     * To notify observers for achange has occurred.
     */
    void notifyObservers();

}
