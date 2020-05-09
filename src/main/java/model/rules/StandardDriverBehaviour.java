package model.rules;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.Map.Entry;

import static constraints.VehicleConstraints.CONST_ACCELERATION;
import static constraints.VehicleConstraints.MAX_VELOCITY;
import static model.entities.vehicle.Vehicle.Status;
import model.ScenarioImpl;
import model.entities.trafficlight.TrafficLight;
import model.entities.trafficlight.TrafficLight.Phase;
import model.entities.vehicle.Vehicle;
import model.environment.Point;
import model.observer.Observer;
import model.rules.sight.DriverSight;
import model.rules.sight.TurningLeft;
import model.rules.utils.Update;

public class StandardDriverBehaviour  extends AbstractDriverBehaviour implements Observer {

    private DriverSight sight;

    private Update setUpdater;
    private ScenarioImpl scenario;
    private Set<Vehicle> vehicles;
    private Set<TrafficLight> trafficLights;
    private Map<Set<Vehicle>, LinkedList<Point>> carPaths;
    private TurningLeft turn;


    public StandardDriverBehaviour(final DriverSight sight) {
        this.sight = sight;
        this.setUpdater = new Update();
        this.vehicles = new HashSet<>();
        this.trafficLights = new HashSet<>();
        this.carPaths = new HashMap<>();
        this.turn = new TurningLeft();
    }


    public final void update(final Object object) {
        this.scenario =  (ScenarioImpl) object;
        this.vehicles = scenario.getVehicles();
        this.carPaths = scenario.getCarPaths();
        this.trafficLights = scenario.getTrafficLights();
        setUpdater.setScenario(this.scenario);
        this.turn.setCarPaths(carPaths);
    }


    public final void roadSight() {
        setVelocity();
        randomization();
        move();
    }

    /*
     * this method set the acceleration (if negative deceleration) of one vehicle, based on the distance from the first obstacle (another car)
     */
    private void setVelocity() {
        for (Vehicle v: vehicles) {
            Optional<Integer> distFromObstacle =  sight.getObstacle(v, this.getVehicles(), scenario.getCrossRoad(), turn);
            Map<Phase, Optional<Integer>> distFromTrafficLight = sight.getTrafficLightObstacle(v.getPosition(), v.getAreaOfControl(), v.getSense(), this.trafficLights);

            if (distFromObstacle.isPresent() && !isPresent(distFromTrafficLight) || distFromObstacle.isPresent() && isPresent(distFromTrafficLight)) {
                System.out.println("1");
                v.setVelocity((distFromObstacle.get() < v.getVelocity()) 
                        ?  distFromObstacle.get() : Math.min(v.getVelocity() + CONST_ACCELERATION, MAX_VELOCITY));

            } else if (distFromObstacle.isEmpty() && isPresent(distFromTrafficLight)) {
                System.out.println("2");
                if (getTrafficLightStatus(distFromTrafficLight).equals(Phase.RED) || getTrafficLightStatus(distFromTrafficLight).equals(Phase.YELLOW)) {
                    v.setVelocity(getTrafficLightDistance(distFromTrafficLight).get() < v.getVelocity()
                            ?  Math.max(getTrafficLightDistance(distFromTrafficLight).get(), 0) : Math.min(v.getVelocity() + CONST_ACCELERATION, MAX_VELOCITY));
                } else {
                    v.setVelocity(Math.min(v.getVelocity() + CONST_ACCELERATION, MAX_VELOCITY));
                }
            } else {
                System.out.println("3");
                v.setVelocity(Math.min(v.getVelocity() + CONST_ACCELERATION, MAX_VELOCITY));
            }
        }
        setUpdater.accept(getVehicles());
    }


    private void randomization() {
        double probSlowdown = Math.random();
        for (Vehicle v: vehicles) {
            v.setVelocity(((v.getVelocity() > 0) && (Math.random() <= probSlowdown)) 
                    ? v.getVelocity() - CONST_ACCELERATION : v.getVelocity());
        }
        setUpdater.accept(getVehicles());
    }

    private void move() { 
        for (Vehicle v: vehicles) {
            for (Entry<Set<Vehicle>, LinkedList<Point>> entry: carPaths.entrySet()) {
                if (entry.getKey().contains(v)) {
                    for (int i = 0; i < entry.getValue().size() - 1; i++) {
                        if (entry.getValue().get(i).equals(v.getPosition())) {
                            v.setPosition(entry.getValue().get(Math.min(entry.getValue().size() - 1, i + v.getVelocity())));
                            if (v.getPosition().equals(entry.getValue().get(entry.getValue().size() - 1))) {
                                v.setStatus(Status.EXITING);
                            }
                            break;
                        }
                    }
                }
            }
        }

        setUpdater.accept(getVehicles());
    }


    public final Set<Vehicle> getVehicles() {
        return vehicles;
    }

}
