package model;

import java.util.List;

import model.entities.vehicle.Vehicle;
import model.rules.Observer;
import model.rules.Subject;

public class Database implements Subject {

    private List<Vehicle> vehicles;
    private List<Observer> observers;

    public Database(final List<Vehicle> vehicles) {
        this.vehicles = vehicles;
    }

    public final void modidyVehicleList(final List<Vehicle> vehicles) {
        this.vehicles = vehicles;
        notifyObservers();
    }

    public final void register(final Observer obj) {
        if (obj == null) {
            throw new NullPointerException("Null Observer");
        }
        if (!observers.contains(obj)) {
            observers.add(obj);
        }
    }

    public final void unregister(final Observer obj) {
        observers.remove(obj);
    }


    public final void notifyObservers() {
        for (Observer obj : observers) {
                obj.update();
        }
    }

    public final List<Vehicle> getUpdate(final Observer obj) {
        return this.vehicles;
    }
}
