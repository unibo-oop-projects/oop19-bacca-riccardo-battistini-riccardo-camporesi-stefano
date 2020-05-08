package model.update;

import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.stream.Collectors;

import com.google.common.collect.ImmutableSet;

import model.entities.trafficlight.TrafficLight;
import utils.Log;

/**
 * This class holds the logic used to update a {@link TrafficLight}.
 * It uses concurrency to update the current phase of each trafficLight
 * of the scenario.
 * 
 * In particular the update task is defined in the method update 
 * as extending the Callable interface.
 */
public class UpdateTrafficLights implements UpdateStrategy<TrafficLight> {

    private final ExecutorService executor;
    private Future<Set<TrafficLight>> ft;

    /**
     * This implementation uses concurrency through the executor framework.
     * @param executor The executor to which submit the updating task
     */
    public UpdateTrafficLights(final ExecutorService executor) {
        this.executor = executor;
    }

    /**
     * Updates the status of the set of {@link TrafficLight} given. 
     * It does so by creating a task that extends Callable and that returns a Set.
     * 
     * This method guarantees that no modifications are made to the given 
     * set of TrafficLights.
     */
    @Override
    public void update(final Set<TrafficLight> trafficLights) {
       Set<TrafficLight> immutableTrafficLights = ImmutableSet.copyOf(trafficLights);
       ft = executor.submit(() -> {
           Set<TrafficLight> ftr = immutableTrafficLights.stream().peek(x -> x.updateStatus())
                                                         .collect(Collectors.toSet());
           return ftr;
       });
    }

    /**
     * Returns a set of updated {@link TrafficLight}s.
     * @return An empty optional if the computation failed or a set with the
     * updated TrafficLights.
     */
    @Override
    public Optional<Set<TrafficLight>> getUpdate() {
        try {
            return Optional.of(ft.get());
        } catch (InterruptedException e) {
            Log.getConsoleLogger().error("Thread has been interrupted", e);
        } catch (ExecutionException e) {
            Log.getConsoleLogger().error("Submitted task aborted", e);
        }
        return Optional.empty();
    }

}
