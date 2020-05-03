package controller.io.data;

import static model.ModelConstraints.Weather;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import controller.data.RoadData;
import controller.data.VehicleData;
import model.observer.Observer;
import model.observer.Subject;

/**
 * That is the model class that will carry the content of the config.yml file.
 */
public final class ScenarioData implements Subject {

        private Weather weather;
        private Set<VehicleData> vehicles;
        private Set<RoadData> roads;
        private Set<Observer> objSet;

        public ScenarioData() { 
            this.vehicles = new HashSet<>();
            this.roads = new HashSet<>();
            this.objSet = new HashSet<>();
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
            this.objSet.add(obj);

        }

        @Override
        public void unregister(final Observer obj) {
            this.objSet.remove(obj);

        }

        @Override
        public void notifyObservers() {

            this.objSet.forEach(obs -> obs.update(this));
        }
}
