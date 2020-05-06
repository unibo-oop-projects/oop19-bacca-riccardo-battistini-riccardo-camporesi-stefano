package model.rules;

import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;

import model.entities.trafficlight.TrafficLight.Status;
import model.observer.Observer;

public abstract class AbstractDriverBehaviour implements DriverBehaviour, Observer {

    public final boolean isPresent(final Map<Status, Optional<Integer>> distFromTrafficLight) {
        for (Entry<Status, Optional<Integer>> entry: distFromTrafficLight.entrySet()) {
            if (entry.getValue().isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public final Optional<Integer> getTrafficLightDistance(final Map<Status, Optional<Integer>> distFromTrafficLight) {
        return distFromTrafficLight.entrySet().stream().findFirst().get().getValue();
    }

    public final Status getTrafficLightStatus(final Map<Status, Optional<Integer>> distFromTrafficLight) {
        return distFromTrafficLight.entrySet().stream().findFirst().get().getKey();
    }

}
