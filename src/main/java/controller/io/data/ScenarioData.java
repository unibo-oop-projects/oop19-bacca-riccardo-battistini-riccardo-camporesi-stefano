package controller.io.data;

import static model.ModelConstraints.Weather;

import java.util.List;
import java.util.Set;

/**
 * That is the model class that will carry the content of the config.yml file.
 */
public final class ScenarioData implements Subject {

        private Weather weather;
        private Set<VehicleInfo> vehicles;
        private Set<RoadInfo> roads;

        public ScenarioData() { }

        public Weather getWeather() {
                return weather;
        }

        public Set<VehicleInfo> getVehicles() {
                return vehicles;
        }

        public Set<RoadInfo> getRoads() {
                return roads;
        }

        public void setWeather(final Weather weather) {
                this.weather = weather;
        }

        public void setVehicles(final Set<VehicleInfo> vehicles) {
                this.vehicles = vehicles;
        }

        public void setRoads(final Set<RoadInfo> roads) {
                this.roads = roads;
        }

        @Override
        public String toString() {
            return "ScenarioData [weather=" + weather + ", vehicles=" + vehicles + ", roads=" + roads + "]";
        }

        @Override
        public void register(Observer obj) {
            this.observer.add(obj);

        }

        @Override
        public void unregister(Observer obj) {
            this.observer.remove(obj);

        }

        @Override
        public void notifyObservers() {

            this.observer.forEach(obs -> obs.update(this));
        }
}
