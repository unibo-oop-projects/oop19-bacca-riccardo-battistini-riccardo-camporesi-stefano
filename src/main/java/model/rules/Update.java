package model.rules;

import java.util.List;
import java.util.function.Consumer;

import model.Database;
import model.entities.vehicle.Vehicle;

/*
 * this class is used to update the vehicle list on the observable class "database" every time needed
 */
public class Update implements Consumer<List<Vehicle>> {

    private Database database;


    public final void accept(final List<Vehicle> vehicles) {
        database.modidyVehicleList(vehicles);
    }

    public final Database getDatabase() {
        return database;
    }

    public final void setDatabase(final Database database) {
        this.database = database;
    }


}
