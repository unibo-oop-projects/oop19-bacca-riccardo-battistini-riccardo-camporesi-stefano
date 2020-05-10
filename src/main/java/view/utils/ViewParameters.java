package view.utils;

import java.util.HashMap;
import java.util.Map;

import view.controllers.UIController;

/**
 * Forse questa classe potrebbe essere osservata da UIController?
 */
public final class ViewParameters {

    // private UIController controller;
    private Map<ControllerVariablesNames, Double> values;

    /**
     * @param controller
     */
    public ViewParameters(final UIController controller) {
        // this.controller = controller;
        this.values = new HashMap<>();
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
    }
}
