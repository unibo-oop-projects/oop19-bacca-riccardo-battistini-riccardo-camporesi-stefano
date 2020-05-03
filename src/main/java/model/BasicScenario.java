package model;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import model.rules.DriverSight;
import model.rules.StandardDriverBehaviour;
import model.entities.vehicle.Vehicle;
import model.environment.Point;


public class BasicScenario {

    private List<Vehicle> vehicles;
    private RulesDatabase database;
    private DriverSight sight;
    private StandardDriverBehaviour behaviour;
    private Map<List<Vehicle>, LinkedList<Point>> carRoutes;


    public BasicScenario() {
        this.carRoutes = new HashMap<>();
        this.vehicles = new LinkedList<>();
        database = new RulesDatabase(this.vehicles);
        sight = new DriverSight();
        behaviour = new StandardDriverBehaviour(sight, database);
        database.register(behaviour);


        database.modidyVehicleList(getVehicles());
    }
    public StandardDriverBehaviour getBehaviour() {
        return behaviour;
    }

    public RulesDatabase getDatabase() {
        return database;
    }

    public List<Vehicle> getVehicles() {
        return vehicles;
    }


}
