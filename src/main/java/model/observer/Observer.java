package model.observer;

public interface Observer {

    /**
     * To take updates from the Subject.
     * 
     * @param object
     */
    void update(Object object);
}
