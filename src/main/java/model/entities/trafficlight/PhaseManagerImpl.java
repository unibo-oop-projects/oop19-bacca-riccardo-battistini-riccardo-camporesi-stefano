package model.entities.trafficlight;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;

import org.apache.commons.lang3.tuple.Pair;

public class PhaseManagerImpl<T> implements PhaseManager<T> {

    private final Queue<Pair<T, Integer>> phaseQueue;
    private final Set<TrafficLightObserver> observers;
    private int timer;
    private Pair<T, Integer> currentPhase;

    public PhaseManagerImpl(final LinkedList<Pair<T, Integer>> list) {
        this.phaseQueue = Objects.requireNonNull(list);
        this.observers = new HashSet<>();
        this.initialize();
        this.timer = this.currentPhase.getValue();
    }

    private void initialize() {
        this.currentPhase = this.phaseQueue.poll();
        this.phaseQueue.add(this.currentPhase);
    }

    /**
     *
     */
    @Override
    public void update() {
        this.timer--;

        if (this.timer == 0) {
            this.initialize();
            this.timer = this.currentPhase.getValue();
            this.notifyObservers();
        }
    }

    /**
     * Adds a new observer to the list of observers of this class.
     *
     * @param obs
     */
    @Override
    public void attach(final TrafficLightObserver obs) {
        Objects.requireNonNull(obs);
        this.observers.add(obs);
    }

    /**
     * @param obs
     */
    @Override
    public void detach(final TrafficLightObserver obs) {
        Objects.requireNonNull(obs);
        this.observers.remove(obs);
    }

    /**
     * this method notify observers to update.
     */
    @Override
    public void notifyObservers() {
        this.observers.forEach(x -> x.updatePhase());
    }

    /**
     * {@inheritDoc}
     */
    public T getCurrentPhase() {
        return currentPhase.getKey(); 
    }

    /**
     * {@inheritDoc}
     */
    public int getCurrentPhaseDuration() {
        return timer;
    }
}
