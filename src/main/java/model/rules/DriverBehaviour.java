package model.rules;


import model.RulesDatabase;
import model.entities.vehicle.Vehicle;

public interface DriverBehaviour {

    void setVehicle(Vehicle vehicle);

    void roadSight(RulesDatabase database);

    void trafficLightSight();
}
