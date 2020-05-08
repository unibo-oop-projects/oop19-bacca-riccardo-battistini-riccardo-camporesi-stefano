package controller.data;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import constraints.Weather;
import model.observer.Observer;
import model.observer.Subject;

/**
 * This class holds all the parameters needed to configure the scenario that will be loaded.
 */
public final class ScenarioData implements Subject {

    private Weather weather;
    private Set<VehicleData> vehicles;
    private Set<RoadData> roads;
    private List<Observer> observers;

    private ScenarioData() {
        this.vehicles = new HashSet<>();
        this.roads = new HashSet<>();
        this.observers = new ArrayList<>();
    }

    public Weather getWeather() {
            return weather;
    }

    public Set<VehicleData> getVehicles() {
            return vehicles;
    }

    public Set<RoadData> getRoads() {
            return roads;
    }

    public void setWeather(final Weather weather) {
            this.weather = weather;
    }

    public void setVehicles(final Set<VehicleData> vehicles) {
            this.vehicles = vehicles;
    }

    public void setRoads(final Set<RoadData> roads) {
            this.roads = roads;
    }

    @Override
    public String toString() {
        return "ScenarioData [weather=" + weather + ", vehicles=" + vehicles + ", roads=" + roads + "]";
    }

    @Override
    public void register(final Observer obj) {
        this.observers.add(obj);
    }

    @Override
    public void unregister(final Observer obj) {
        this.observers.remove(obj);
    }

    @Override
    public void notifyObservers() {
        this.observers.forEach(obs -> obs.update(this));
    }

    /**
     * @return a new RoadData instance
     */
    public static ScenarioData getInstance() {
        return ScenarioDataHolder.INSTANCE;
    }

    /**
     * @create a new RoadData instance
     */
    private static class ScenarioDataHolder {
        private static final ScenarioData INSTANCE = new ScenarioData();
    }
}
