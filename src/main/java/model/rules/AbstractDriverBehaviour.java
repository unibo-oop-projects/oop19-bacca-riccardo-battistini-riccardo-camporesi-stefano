package model.rules;

import model.entities.vehicle.Vehicle;

public abstract class AbstractDriverBehaviour implements DriverBehaviour, Observer {

    private Vehicle vehicle;

    public final void setVehicle(final Vehicle vehicle) {
        this.vehicle = vehicle;
    }

}
