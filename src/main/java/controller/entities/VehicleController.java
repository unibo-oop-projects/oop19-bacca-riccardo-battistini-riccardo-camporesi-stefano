package controller.entities;

import model.BasicScenario;

public class VehicleController {

    private BasicScenario scen = new BasicScenario();

    public final void compute() {
        scen.getBehaviour().roadSight(scen.getDatabase());
    }
}
