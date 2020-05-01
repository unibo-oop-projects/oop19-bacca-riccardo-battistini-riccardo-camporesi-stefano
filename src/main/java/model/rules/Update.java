package model.rules;

import java.util.List;
import java.util.function.Consumer;

import model.RulesDatabase;
import model.entities.vehicle.Vehicle;

/*
 * this class is used to update the vehicle list on the observable class "database" every time needed
 */
public class Update implements Consumer<List<Vehicle>> {

    private RulesDatabase database;


    public final void accept(final List<Vehicle> vehicles) {
        database.modidyVehicleList(vehicles);
    }

    public final RulesDatabase getDatabase() {
        return database;
    }

    public final void setDatabase(final RulesDatabase database) {
        this.database = database;
    }


}
