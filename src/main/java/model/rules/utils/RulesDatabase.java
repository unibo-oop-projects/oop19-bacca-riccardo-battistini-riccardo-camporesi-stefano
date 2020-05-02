package model.rules.utils;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import model.entities.vehicle.Vehicle;
import model.observer.Observer;
import model.observer.Subject;

public class RulesDatabase implements Subject {

    private Set<Vehicle> vehicles;
    private Set<Observer> observers;

    public RulesDatabase() {
        this.observers = new HashSet<>();
        this.vehicles = new HashSet<>();
    }

    public final void modifyVehicleList(final Set<Vehicle> vehicles) {
        this.vehicles = vehicles;
        notifyObservers();
    }

    public final void register(final Observer obj) {
        observers.add(Optional.of(obj).orElseThrow());
    }

    public final void unregister(final Observer obj) {
        observers.remove(obj);
    }


    public final void notifyObservers() {
        observers.forEach(x -> x.update(this.vehicles));
    }
}
