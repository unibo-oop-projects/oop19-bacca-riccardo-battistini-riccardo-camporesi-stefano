package model;

import java.util.LinkedList;
import java.util.Map;
import java.util.Set;

import model.entities.trafficlight.TrafficLight;
import model.entities.vehicle.Vehicle;
import model.environment.Point;
import model.observer.Observer;
import model.rules.StandardDriverBehaviour;
import model.rules.utils.RulesDatabase;

public interface Scenario extends Observer {

    void createEntities();

    void createRulesDatabase();

    void update(Object object);

    RulesDatabase getDatabase();

    void update(double deltaTime);

    StandardDriverBehaviour getBehaviour();

    Set<Vehicle> getVehicles();

    void setVehicles(Set<Vehicle> vehicles);

    Map<Set<Vehicle>, LinkedList<Point>> getCarPaths();

    Set<TrafficLight> getTrafficLights();

    void setTrafficLights(Set<TrafficLight> trafficLights);

    ScenarioStatus getStatus();

    void setStatus(ScenarioStatus status);

    Point getCrossRoad();
}
