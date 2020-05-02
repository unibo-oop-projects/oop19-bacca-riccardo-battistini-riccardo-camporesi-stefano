package model;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

import model.entities.vehicle.Vehicle;
import model.observer.Observer;
import model.observer.Subject;

public class RulesDatabase implements Subject {

    private List<Vehicle> vehicles;
    private List<Observer> observers;

    public RulesDatabase(final List<Vehicle> vehicles) {
        this.observers = new LinkedList<>();
        this.vehicles = vehicles;
    }

    public final void modidyVehicleList(final List<Vehicle> vehicles) {
        this.vehicles = vehicles;
        notifyObservers();
    }

    public final void register(final Observer obj) {
        this.observers.add(Optional.of(obj).orElseThrow());
    }

    public final void unregister(final Observer obj) {
        observers.remove(obj);
    }


    public final void notifyObservers() {
        observers.forEach(x -> x.update());
    }

    public final List<Vehicle> getUpdate(final Observer obj) {
        return this.vehicles;
    }
}
