package view.utils;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import view.utils.observer.Observer;
import view.utils.observer.ViewSubject;

public final class ViewParameters implements ViewSubject {

    private Map<ControllerVariablesNames, Double> values = new HashMap<>();
    private List<Observer> observers;


    public ViewParameters() {
        super();
        this.observers = new LinkedList<>();
    }
    /**
     * @return the values
     */
    public Map<ControllerVariablesNames, Double> getValues() {
        return values;
    }

    /**
     * @param values the values to set
     */
    public void setValues(final Map<ControllerVariablesNames, Double> values) {
        this.values = values;
        this.notifyObservers();
    }


    public void register(final Observer obj) {
        this.observers.add(Optional.of(obj).orElseThrow());
    }

    @Override
    public void unregister(final Observer obj) {
        observers.remove(obj);
    }

    @Override
    public void notifyObservers() {
        this.observers.forEach(x -> x.update());
    }

    @Override
    public Map<ControllerVariablesNames, Double> getUpdate(final Observer obj) {
        return this.getValues();
    }

}
