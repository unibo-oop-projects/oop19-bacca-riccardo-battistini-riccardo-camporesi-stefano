package model.rules.utils;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import model.ScenarioImpl;
import model.observer.Observer;
import model.observer.Subject;

public class RulesDatabase implements Subject {

    private Set<Observer> observers;
    private ScenarioImpl scenario;

    public RulesDatabase() {
        this.observers = new HashSet<>();
   }

    public final void modifyScenarioInstance(final ScenarioImpl scenario) {
        this.scenario = scenario;
        notifyObservers();
    }

    public final void register(final Observer obj) {
        observers.add(Optional.of(obj).orElseThrow());
    }

    public final void unregister(final Observer obj) {
        observers.remove(obj);
    }


    public final void notifyObservers() {
        observers.forEach(x -> x.update(this.scenario));
    }
}
