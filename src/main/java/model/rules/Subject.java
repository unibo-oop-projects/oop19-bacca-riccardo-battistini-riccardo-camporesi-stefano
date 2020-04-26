package model.rules;

import java.util.List;

import model.entities.vehicle.Vehicle;


public interface Subject {

    void register(Observer obj);
    void unregister(Observer obj);

    //method to notify observers of change
    void notifyObservers();

    //method to get updates from subject
    List<Vehicle> getUpdate(Observer obj);

}
