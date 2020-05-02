package controller.io.data;

import static model.ModelConstraints.GRIDHEIGTH;
import static model.ModelConstraints.GRIDWIDTH;
import static model.ModelConstraints.Weather;

import java.util.List;
import java.util.Set;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import controller.io.validation.ValueOfEnum;
import model.observer.Observer;
import model.observer.Subject;

/**
 * That is the model class that will carry the content of the config.yml file.
 */
public final class ScenarioData implements Subject {

        @NotNull
        private String name;
        private List<Observer> observer;

        @Size(min = MINGRIDHEIGTH, max = MAXGRIDHEIGTH, 
                message = "The value representing the height of the grid must be comprised between {min} and {max}")
        private int gridHeight;

        @Size(min = MINGRIDWIDTH, max = MAXGRIDWIDTH, 
                message = "The value representing the width of the grid must be comprised between {min} and {max}")
        private int gridWidth;

        @ValueOfEnum(enumClass = Weather.class, message = "it must be any of {enumClass}")
        private String weather;

        private Set<VehicleInfo> vehicles;
        private Set<RoadInfo> roads;

        public ScenarioData() { }

        public String getName() {
                return name;
        }

        public int getGridHeight() {
                return gridHeight;
        }

        public int getGridWidth() {
                return gridWidth;
        }

        public String getWeather() {
                return weather;
        }

        public Set<VehicleInfo> getVehicles() {
                return vehicles;
        }

        public Set<RoadInfo> getRoads() {
                return roads;
        }

        public void setName(final String name) {
                this.name = name;
        }

        public void setGridHeight(final int gridHeight) {
                this.gridHeight = gridHeight;
        }

        public void setGridWidth(final int gridWidth) {
                this.gridWidth = gridWidth;
        }

        public void setWeather(final String weather) {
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
                return "ScenarioData [name=" + name + ", gridHeight=" + gridHeight + ", gridWidth=" + gridWidth
                                + ", weather=" + weather + ", vehicles=" + vehicles + ", roads=" + roads + "]";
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
