package model.rules;

import java.util.List;
import java.util.Optional;

import org.apache.commons.lang3.tuple.Pair;

import controller.io.ModelConstraints;
import controller.io.ModelConstraints.DirOfMovement;
import model.entities.Vehicle;
import model.Database;

import observer.Observer;
import observer.Subject;

public class StandardDriverBehaviour  extends AbstractDriverBehaviour implements DriverBehaviour, Observer {

    private DriverSight sight;
    private List<Vehicle> vehicles;
    private Subject database;
    private Update listUpdater = new Update();

    public StandardDriverBehaviour(final DriverSight sight, final Subject subject) {
        this.sight = sight;
        this.database = subject;
    }


    public final void update() {
        List<Vehicle> vehicle = (List<Vehicle>) database.getUpdate(this);
        this.vehicles = !vehicle.equals(vehicles) ? vehicle : vehicles;
    }


    public final void roadSight(final Database database) {
        listUpdater.setDatabase(database);

        setVelocity();
        randomization();
        move();
    }

    /*
     * this vehicle set the acceleration (if negative deceleration) of one vehicle, based on the distance from the first obstacle (another car)
     */
    private void setVelocity() {
        for (Vehicle v: vehicles) {
            Optional<Integer> distFromObstacle =  sight.getObstacle(v.getPosition(), v.getAreaOfControl(), v.getSense(), this.getVehicles());
            if (distFromObstacle.isPresent()) {
                v.setVelocity((distFromObstacle.get() < v.getVelocity()) 
                        ?  distFromObstacle.get() : Math.min(v.getVelocity() + ModelConstraints.CONST_ACCELERATION, ModelConstraints.MAXVELOCITY));
            }
        }
        listUpdater.accept(getVehicles());
    }


    private void randomization() {
        double probSlowdown = 0.75;
        for (Vehicle v: vehicles) {
            v.setVelocity(((v.getVelocity() > 0) && (Math.random() <= probSlowdown)) 
                    ? v.getVelocity() - ModelConstraints.CONST_ACCELERATION : v.getVelocity());
        }
        listUpdater.accept(getVehicles());
    }

    private void move() { 
        for (Vehicle v: vehicles) {
            DirOfMovement sense = v.getSense();
            switch (sense) {
                case WEST_EAST:
                    v.setPosition(Pair.of(v.getPosition().getLeft() + v.getVelocity(), v.getPosition().getRight()));
                    break;

                case EAST_WEST:
                    v.setPosition(Pair.of(v.getPosition().getLeft() - v.getVelocity(), v.getPosition().getRight()));
                    break;

                case NORTH_SOUTH:
                    v.setPosition(Pair.of(v.getPosition().getLeft(), v.getPosition().getRight() - v.getVelocity()));
                    break;

                case SOUTH_NORTH:
                    v.setPosition(Pair.of(v.getPosition().getLeft(), v.getPosition().getRight() + v.getVelocity()));
                    break;
            default:
                break;
            }
        }
        listUpdater.accept(getVehicles());
    }


    @Override
    public void trafficLightSight() {
    }


    public final List<Vehicle> getVehicles() {
        return vehicles;
    }

}
