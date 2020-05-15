package model.rules;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.Map.Entry;

import static constraints.VehicleConstraints.CONST_ACCELERATION;
import static constraints.VehicleConstraints.Status;
import model.ScenarioImpl;
import model.entities.trafficlight.TrafficLight;
import model.entities.trafficlight.TrafficLight.Phases;
import model.entities.vehicle.Vehicle;
import model.environment.Point;
import model.observer.Observer;
import model.rules.sight.DriverSight;
import model.rules.sight.TurningLeft;
import model.rules.utils.Update;

public class StandardDriverBehaviour extends AbstractDriverBehaviour implements Observer {

    private final DriverSight sight;

    private final Update setUpdater;
    private ScenarioImpl scenario;
    private Set<Vehicle> vehicles;
    private Set<TrafficLight> trafficLights;
    private Map<Set<Vehicle>, LinkedList<Point>> carPaths;
    private final TurningLeft turn;

    public StandardDriverBehaviour(final DriverSight sight) {
        this.sight = sight;
        this.setUpdater = new Update();
        this.vehicles = new HashSet<>();
        this.trafficLights = new HashSet<>();
        this.carPaths = new HashMap<>();
        this.turn = new TurningLeft();
    }

    @Override
    public final void update(final Object object) {
        this.scenario = (ScenarioImpl) object;
        this.vehicles = this.scenario.getVehicles();
        this.carPaths = this.scenario.getCarPaths();
        this.trafficLights = this.scenario.getTrafficLights();
        this.setUpdater.setScenario(this.scenario);
        this.turn.setCarPaths(this.carPaths);
    }

    @Override
    public final void roadSight() {
        this.setVelocity();
        this.randomization();
        this.move();
    }

    /*
     * this method set the acceleration (if negative deceleration) of one vehicle,
     * based on the distance from the first obstacle (another car)
     */
    private void setVelocity() {
        for (final Vehicle v : this.vehicles) {
            //System.out.println(v.getPosition());
            //System.out.println("velocità prima: " + v.getVelocity());
            final Optional<Integer> distFromObstacle = this.sight.getObstacle(v, this.getVehicles(), this.scenario.getCrossRoad(), this.turn);
            final Map<Phases, Optional<Integer>> distFromTrafficLight = this.sight.getTrafficLightObstacle(v, this.trafficLights);
            //System.out.println(distFromTrafficLight);
            if (distFromObstacle.isPresent() && !this.isPresent(distFromTrafficLight)
                    || distFromObstacle.isPresent() && this.isPresent(distFromTrafficLight)) {
                //System.out.println("1");
                v.setVelocity((distFromObstacle.get() <= v.getVelocity()) ? distFromObstacle.get()
                        : Math.min(v.getVelocity() + CONST_ACCELERATION, v.getMaxVel()));

            } else if (distFromObstacle.isEmpty() && this.isPresent(distFromTrafficLight)) {
                //System.out.println("2");
                if (this.getTrafficLightStatus(distFromTrafficLight).equals(Phases.RED)
                        || this.getTrafficLightStatus(distFromTrafficLight).equals(Phases.YELLOW)) {
                    //System.out.println("ciaooooo");
                    v.setVelocity(this.getTrafficLightDistance(distFromTrafficLight).get() <= v.getVelocity()
                            ? this.getTrafficLightDistance(distFromTrafficLight).get()
                            : Math.min(v.getVelocity() + CONST_ACCELERATION, v.getMaxVel()));
                } else { //if trafficLight phase is green
                    //System.out.println("caccabubu");
                    v.setVelocity(Math.min(v.getVelocity() + CONST_ACCELERATION, v.getMaxVel()));
                }
            } else {    //there aren't obstacles in front of the vehicle
                //System.out.println("3");
                v.setVelocity(Math.min(v.getVelocity() + CONST_ACCELERATION, v.getMaxVel()));
            }
            if (v.getVelocity() == 0) {
                v.setStatus(Status.IDLE);
            } else {
                v.setStatus(Status.RUNNING);
            }
            //System.out.println("velocità dopo: " + v.getVelocity());
        }
        this.setUpdater.accept(this.getVehicles());
    }

    private void randomization() {
        /*final double probSlowdown = Math.random();
        for (final Vehicle v : this.vehicles) {
            v.setVelocity(
                    ((v.getVelocity() > 0) && (Math.random() <= probSlowdown)) ? v.getVelocity() - CONST_ACCELERATION
                            : v.getVelocity());
        }
        this.setUpdater.accept(this.getVehicles());*/
    }

    private void move() {
        for (final Vehicle v : this.vehicles) {
            //System.out.println("movimento PRIMA " + v.getPosition());
            for (final Entry<Set<Vehicle>, LinkedList<Point>> entry : this.carPaths.entrySet()) {
                if (entry.getKey().contains(v)) {
                    for (int i = 0; i < entry.getValue().indexOf(entry.getValue().getLast()); i++) {
                        if (entry.getValue().get(i).equals(v.getPosition())) {
                            v.setPosition(entry.getValue().get(Math.min(entry.getValue().indexOf(entry.getValue().getLast()), i + v.getVelocity())));
                            if (v.getPosition().equals(entry.getValue().getLast())) {
                                v.setStatus(Status.EXITING);
                            }
                            //System.out.println("DOPO: " + v.getPosition());
                            break;
                        }
                    }
                }
            }
        }

        this.setUpdater.accept(this.getVehicles());
    }

    public final Set<Vehicle> getVehicles() {
        return this.vehicles;
    }

}
