package model.rules;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.Map.Entry;

import org.apache.commons.lang3.tuple.Pair;

import model.ModelConstraints;
import model.entities.trafficlight.TrafficLight;
import model.entities.vehicle.Vehicle;
import model.observer.Observer;
import model.rules.sight.DriverSight;
import model.rules.utils.RulesDatabase;
import model.rules.utils.Update;

public class StandardDriverBehaviour  extends AbstractDriverBehaviour implements Observer {

    private DriverSight sight;
    private Set<Vehicle> vehicles;
    private Update setUpdater;
    private Map<Set<Vehicle>, LinkedList<Pair<Integer, Integer>>> carPaths;
    private Set<TrafficLight> trafficLights;

    public StandardDriverBehaviour(final DriverSight sight, final Map<Set<Vehicle>, LinkedList<Pair<Integer, Integer>>> carPaths, final Set<TrafficLight> trafficLights) {
        this.sight = sight;
        this.vehicles = new HashSet<>();
        this.setUpdater = new Update();
        this.carPaths = carPaths;
        this.trafficLights = trafficLights;
    }


    @SuppressWarnings("unchecked")
    public final void update(final Object object) {
        this.vehicles = (Set<Vehicle>) object;
    }


    public final void roadSight(final RulesDatabase database) {
        setUpdater.setDatabase(database);

        setVelocity();
        randomization();
        move();
    }

    /*
     * this method set the acceleration (if negative deceleration) of one vehicle, based on the distance from the first obstacle (another car)
     */
    private void setVelocity() {
        for (Vehicle v: vehicles) {
            Optional<Integer> distFromObstacle =  sight.getCarObstacle(v.getPosition(), v.getAreaOfControl(), v.getSense(), this.getVehicles());
            if (distFromObstacle.isPresent()) {
                v.setVelocity((distFromObstacle.get() < v.getVelocity()) 
                        ?  distFromObstacle.get() : Math.min(v.getVelocity() + ModelConstraints.CONST_ACCELERATION, ModelConstraints.MAXVELOCITY));
            }
        }
        setUpdater.accept(getVehicles());
    }


    private void randomization() {
        double probSlowdown = Math.random();
        for (Vehicle v: vehicles) {
            v.setVelocity(((v.getVelocity() > 0) && (Math.random() <= probSlowdown)) 
                    ? v.getVelocity() - ModelConstraints.CONST_ACCELERATION : v.getVelocity());
        }
        setUpdater.accept(getVehicles());
    }

    private void move() { 
        for (Vehicle v: vehicles) {
            for (Entry<Set<Vehicle>, LinkedList<Pair<Integer, Integer>>> entry: carPaths.entrySet()) {
                if (entry.getKey().contains(v)) {
                    for (int i = 0; i < entry.getValue().size() - 1; i++) {
                        if (entry.getValue().get(i).equals(v.getPosition())) {
                            v.setPosition(entry.getValue().get(i + v.getVelocity()));
                        }
                    }
                }
            }
        }

        setUpdater.accept(getVehicles());
    }


    @Override
    public void trafficLightSight() {
    }


    public final Set<Vehicle> getVehicles() {
        return vehicles;
    }

}
