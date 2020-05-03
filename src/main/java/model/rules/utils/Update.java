package model.rules.utils;

import java.util.Set;
import java.util.function.Consumer;

import model.entities.vehicle.Vehicle;

/*
 * this class is used to update the vehicle list on the observable class "database" every time needed
 */
public class Update implements Consumer<Set<Vehicle>> {

    private RulesDatabase database;


    public final void accept(final Set<Vehicle> vehicles) {
        database.modifyVehicleList(vehicles);
    }

    public final RulesDatabase getDatabase() {
        return database;
    }

    public final void setDatabase(final RulesDatabase database) {
        this.database = database;
    }


}
