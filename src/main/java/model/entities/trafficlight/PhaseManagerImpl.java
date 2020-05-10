package model.entities.trafficlight;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;

import org.apache.commons.lang3.tuple.Pair;

import model.observer.Observer;
import utils.counter.BoundedCounter;
import utils.counter.BoundedCounterImpl;
import utils.counter.CounterImpl;

public class PhaseManagerImpl<T> implements PhaseManager<T> {

    private final Queue<Pair<T, Integer>> phaseQueue;
    private final Set<Observer> observers;
    private final BoundedCounter timer;
    private Pair<T, Integer> currentPhase;

    public PhaseManagerImpl(final LinkedList<Pair<T, Integer>> list) {
        this.phaseQueue = list;
        this.observers = new HashSet<>();
        this.initialize();
        this.timer = new BoundedCounterImpl(currentPhase.getValue(),
                new CounterImpl(0));
    }

    private void initialize() {
        this.currentPhase = phaseQueue.poll();
        this.phaseQueue.add(currentPhase);
    }

    /**
     * 
     */
    public void update() {
        this.timer.increment();

        if (timer.isOver()) {
            this.initialize();
            this.timer.reset(currentPhase.getValue());
            this.notifyObservers();
        }
    }

    /**
     * Adds a new observer to the list of observers of this class.
     * @param obs
     */
    public void register(final Observer obs) {
        Objects.requireNonNull(obs);
        this.observers.add(obs);
    }

    /**
     * @param obs
     */
    public void unregister(final Observer obs) {
        Objects.requireNonNull(obs);
        this.observers.remove(obs);
    }

    /**
     * this method notify observers to update.
     */
    public void notifyObservers() {
        this.observers.forEach(x -> x.update(this));
    }
}
