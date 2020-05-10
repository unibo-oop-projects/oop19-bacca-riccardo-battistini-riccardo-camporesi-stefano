package view.utils.observer;

import java.util.Map;

import view.utils.ControllerVariablesNames;

public interface ViewSubject {

    void register(Observer obj);

    void unregister(Observer obj);

    // method to notify observers of change
    void notifyObservers();

    // method to get updates from subject
    Map<ControllerVariablesNames, Double> getUpdate(Observer obj);

}
