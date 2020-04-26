package model.rules;

import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.lang3.tuple.Pair;

import java.util.Optional;

import model.ModelConstraints.DirOfMovement;
import model.entities.vehicle.Vehicle;

public class DriverSight {
 
    public final Optional<Integer> getObstacle(final Pair<Integer, Integer> actualPos, final int areaOfControl, final DirOfMovement sense, final List<Vehicle> vehicles) {
        List<Vehicle> equalSense = vehicles.stream().filter(x -> x.getSense().equals(sense)).collect(Collectors.toList());
        for (Vehicle v : equalSense) {
            if (sense.equals(DirOfMovement.EAST_WEST) || sense.equals(DirOfMovement.WEST_EAST)) {
                return ((v.getPosition().getLeft() >= actualPos.getLeft()) && (v.getPosition().getLeft() <= actualPos.getLeft() + areaOfControl))
                        ? getDistFromObstacle(v.getPosition().getLeft(), actualPos.getLeft()) : Optional.empty();
            } else {
                return ((v.getPosition().getRight() >= actualPos.getRight()) && (v.getPosition().getRight() <= actualPos.getRight() + areaOfControl)) 
                        ? getDistFromObstacle(v.getPosition().getRight(), actualPos.getRight()) : Optional.empty();
            }
        }
        return Optional.empty();
    }

    private Optional<Integer> getDistFromObstacle(final int obstaclePos, final int vehiclePos) {
        return Optional.of(obstaclePos - vehiclePos - 1);
    }

}
