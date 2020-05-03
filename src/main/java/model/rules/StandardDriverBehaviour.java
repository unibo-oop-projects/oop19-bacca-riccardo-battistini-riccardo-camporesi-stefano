package model.rules;

import java.util.List;
import java.util.Optional;

import model.RulesDatabase;
import model.ModelConstraints;
import model.ModelConstraints.DirOfMovement;
import model.entities.vehicle.Vehicle;
import model.environment.Point;

public class StandardDriverBehaviour  extends AbstractDriverBehaviour implements Observer {

    private DriverSight sight;
    private List<Vehicle> vehicles;
    private Subject database;
    private Update listUpdater = new Update();

    public StandardDriverBehaviour(final DriverSight sight, final Subject subject) {
        this.sight = sight;
        this.database = subject;
    }


    public final void update() {
        List<Vehicle> vehicle = database.getUpdate(this);
        this.vehicles = !vehicle.equals(vehicles) ? vehicle : vehicles;
    }


    public final void roadSight(final RulesDatabase database) {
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
                        ?  distFromObstacle.get() : Math.min(v.getVelocity() + ModelConstraints.CONST_ACCELERATION, ModelConstraints.MAX_VELOCITY));
            }
        }
        listUpdater.accept(getVehicles());
    }


    private void randomization() {
        double probSlowdown = Math.random();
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
                    v.setPosition(Point.of(v.getPosition().getX() + v.getVelocity(), v.getPosition().getY()));
                    break;

                case EAST_WEST:
                    v.setPosition(Point.of(v.getPosition().getX() - v.getVelocity(), v.getPosition().getY()));
                    break;

                case NORTH_SOUTH:
                    v.setPosition(Point.of(v.getPosition().getX(), v.getPosition().getY() - v.getVelocity()));
                    break;

                case SOUTH_NORTH:
                    v.setPosition(Point.of(v.getPosition().getX(), v.getPosition().getY() + v.getVelocity()));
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
