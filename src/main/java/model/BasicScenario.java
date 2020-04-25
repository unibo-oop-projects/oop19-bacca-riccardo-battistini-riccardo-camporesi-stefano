package model;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.lang3.tuple.Pair;

import Vehicles.Vehicle;
import Vehicles.VehicleBuilder;
import base.ModelConstraints.DirOfMovement;
import rules.DriverSight;
import rules.StandardDriverBehaviour;

public class BasicScenario {
    
    private static final int MINVELOCITY = 20;
    private static final int MINACCELERATION = 10;
    private static final int AREAOFCONTROL = 15;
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

    /*
     * this method set the route that every car has to do from start to finisch (departure and destination into a map with pair, with
     * shortest path algorithm of JgraphT)
     */
    private void setRoute(Vehicle vehicle) {     
        for(Entry<List<Vehicle>, List<Pair<Integer, Integer>>> entry: carRoutes.entrySet()) {
            if(entry.getValue().get(entry.getValue().size()-1).equals(vehicle.getDestination()) && entry.getValue().get(0).equals(vehicle.getDeparture())) {
                entry.getKey().add(vehicle);
            }
            else {
                List<Vehicle> list = new LinkedList<>();
                list.add(vehicle);
                //entry.put(list, //metodo che calcola il percorso con le pair avendo pair di partenza e di desstinazione)
            }
        }     
    }

    public Vehicle createVehicles() {       
        Vehicle vehicle = new VehicleBuilder()
                .setVelocity(MINVELOCITY + 1)
                .setAcceleration(MINACCELERATION)
                .setAreaOfControl(AREAOFCONTROL)
                .setDeparture(0, 0)
                .setDestination(20, 20)
                .setSense(DirOfMovement.EAST_WEST)               
                .build();
        setRoute(vehicle);
        return vehicle;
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
