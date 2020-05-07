package model.rules;

import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;

import model.entities.trafficlight.TrafficLight.Status;
import model.observer.Observer;

public abstract class AbstractDriverBehaviour implements DriverBehaviour, Observer {

    /**
     * @param distFromTrafficLight
     * @return false if there is one value of the specified map with empty optional.
     */
    public final boolean isPresent(final Map<Status, Optional<Integer>> distFromTrafficLight) {
        for (Entry<Status, Optional<Integer>> entry: distFromTrafficLight.entrySet()) {
            if (entry.getValue().isEmpty()) {
                return false;
            }
        }
        return true;
    }

    /**
     * 
     * @param distFromTrafficLight
     * @return the only value of the specified map.
     */
    public final Optional<Integer> getTrafficLightDistance(final Map<Status, Optional<Integer>> distFromTrafficLight) {
        return distFromTrafficLight.entrySet().stream().findFirst().get().getValue();
    }

    /**
     * 
     * @param distFromTrafficLight
     * @return the only key associated with the only value on this map.
     */
    public final Status getTrafficLightStatus(final Map<Status, Optional<Integer>> distFromTrafficLight) {
        return distFromTrafficLight.entrySet().stream().findFirst().get().getKey();
    }

}
