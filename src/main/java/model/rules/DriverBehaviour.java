package model.rules;


import model.Database;
import model.entities.Vehicle;

public interface DriverBehaviour {

    void setVehicle(Vehicle vehicle);

    void roadSight(Database database);

    void trafficLightSight();
}
