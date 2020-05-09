package model.update;

import java.util.Optional;
import java.util.Set;

import model.Entity;
import model.entities.trafficlight.TrafficLight;

/**
 * This interface states the logic of updating entities of the specified parameter.
 * It can be implemented with or without concurrency.
 * @param <T> the type of entity to be updated
 */
public interface UpdateStrategy<T extends Entity> {

    /**
     * Executes the update method on the given set of entities.
     * @param toUpdate The Set of entities to be updated
     */
    void update(Set<T> toUpdate);

    /**
     * 
     * @return s
     */
    Optional<Set<TrafficLight>> getUpdate();
}
