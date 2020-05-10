package model.observer;

public interface Subject {

    /**
     * To register new observer to the specified Subject.
     * 
     * @param obj
     */
    void register(Observer obj);

    /**
     * To unregister an observer from this Subject.
     * 
     * @param obj
     */
    void unregister(Observer obj);

    /**
     * To notify observers for achange has occurred.
     */
    void notifyObservers();

}
