package model;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.lang3.tuple.Pair;


import model.entities.Vehicle;
import model.rules.DriverSight;
import model.rules.StandardDriverBehaviour;
import model.entities.vehicle.Vehicle;


public class BasicScenario {

    private List<Vehicle> vehicles;
    private Database database;
    private DriverSight sight;
    private StandardDriverBehaviour behaviour;
    private Map<List<Vehicle>, List<Pair<Integer, Integer>>> carRoutes;


    public BasicScenario() {
        this.carRoutes = new HashMap<>();
        this.vehicles = new LinkedList<>();
        database = new Database(this.vehicles);
        sight = new DriverSight();
        behaviour = new StandardDriverBehaviour(sight, database);
        database.register(behaviour);

        for(int i=0; i<15; i++) {
            vehicles.add(createVehicles());
        }

        database.modidyVehicleList(getVehicles());
    }
    public StandardDriverBehaviour getBehaviour() {
        return behaviour;
    }

    public Database getDatabase() {
        return database;
    }

    public List<Vehicle> getVehicles() {
        return vehicles;
    }


}
