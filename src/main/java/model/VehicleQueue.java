package model;

import java.util.Set;

import model.entities.road.Road;
import model.entities.vehicle.Vehicle;

/**
 * Handles the creation of vehicles and their elimination. It must be attached
 * to a {@link Lane} to work properly.
 */
public interface VehicleQueue {

    /**
     * 
     * Vehicles will be created at the starting point of the associated lane and
     * removed when they reach the last point of the associated lane.
     * @param vehicles
     * @param roads
     */
    void attachToLane(Set<Vehicle> vehicles, Set<Road> roads);

    /**
     * If there are vehicles in the ending point of the lane, removes them.
     * 
     * @param v
     */
    void flush(Vehicle v);

}
