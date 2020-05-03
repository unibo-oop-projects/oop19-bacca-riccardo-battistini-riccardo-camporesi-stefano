package controller.entities;

import model.Scenario;
import model.ScenarioImpl;

public class VehicleController {

    private Scenario scen = new ScenarioImpl();

    public final void compute() {
        scen.getBehaviour().roadSight(scen.getDatabase());
    }
}
