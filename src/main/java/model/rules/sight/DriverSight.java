package model.rules.sight;

import java.util.List;
import java.util.stream.Collectors;

import java.util.Optional;
import java.util.Set;

import model.ModelConstraints.DirOfMovement;
import model.entities.vehicle.Vehicle;
import model.environment.Point;

public class DriverSight {
 
    public final Optional<Integer> getObstacle(final Point actualPos, final int areaOfControl, final DirOfMovement sense, final List<Vehicle> vehicles) {
        List<Vehicle> equalSense = vehicles.stream().filter(x -> x.getSense().equals(sense)).collect(Collectors.toList());
        for (Vehicle v : equalSense) {
            if (sense.equals(DirOfMovement.EAST_WEST) || sense.equals(DirOfMovement.WEST_EAST)) {
                return ((v.getPosition().getX() >= actualPos.getX()) && (v.getPosition().getX() <= actualPos.getX() + areaOfControl))
                        ? getDistFromObstacle(v.getPosition().getX(), actualPos.getX()) : Optional.empty();
            } else {
                return ((v.getPosition().getY() >= actualPos.getY()) && (v.getPosition().getY() <= actualPos.getY() + areaOfControl)) 
                        ? getDistFromObstacle(v.getPosition().getY(), actualPos.getY()) : Optional.empty();
            }
        }
        return Optional.empty();
    }

    private Optional<Integer> getDistFromObstacle(final int obstaclePos, final int vehiclePos) {
        return Optional.of(obstaclePos - vehiclePos - 1);
    }

    public final Optional<Integer> getTrafficLightObstacle(final Pair<Integer, Integer> actualPos, final int areaOfControl, final DirOfMovement sense, final List<Vehicle> vehicles) {
        //trovare distanza dal semaforo, che è nella mia stessa direzione per forza quindi la direzione non serve TOP
        return null;

    }

}
