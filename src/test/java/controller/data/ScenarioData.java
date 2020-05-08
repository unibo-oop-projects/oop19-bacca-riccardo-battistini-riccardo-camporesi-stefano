package controller.data;

import java.util.HashSet;
import java.util.Set;

import constraints.Weather;

/**
 * This class holds all the parameters needed to configure the scenario that will be loaded.
 */
public final class ScenarioData {

    private Weather weather;
    private Set<VehicleData> vehicles;
    private Set<RoadData> roads;

    private ScenarioData() {
        this.vehicles = new HashSet<>();
        this.roads = new HashSet<>();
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
