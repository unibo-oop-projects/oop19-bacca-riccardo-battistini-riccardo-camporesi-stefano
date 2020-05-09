package model.rules.sight;


import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import constraints.DirOfMovement;
import model.entities.trafficlight.TrafficLight;
import model.entities.vehicle.Vehicle;
import model.environment.Point;
import model.entities.trafficlight.TrafficLight.Status;

public class DriverSight {
 
    public final Optional<Integer> getObstacle(final Point actualPos, final int areaOfControl, final DirOfMovement sense, final Set<Vehicle> set) {
        Set<Vehicle> equalSense = set.stream().filter(x -> x.getSense().equals(sense) && !x.getPosition().equals(actualPos)).collect(Collectors.toSet());

        if (equalSense.isEmpty()) {
            return Optional.empty();
        } else {
            for (Vehicle v : equalSense) {
                switch (sense) {
                case EAST_WEST:
                    return ((v.getPosition().getX() <= actualPos.getX()) && (v.getPosition().getX() >= actualPos.getX() - areaOfControl))
                            ? getDistFromObstacle(actualPos.getX(), v.getPosition().getX()) : Optional.empty();
                case WEST_EAST:
                    return ((v.getPosition().getX() >= actualPos.getX()) && (v.getPosition().getX() <= actualPos.getX() + areaOfControl))
                            ? getDistFromObstacle(v.getPosition().getX(), actualPos.getX()) : Optional.empty();
                case NORTH_SOUTH:
                    return ((v.getPosition().getY() <= actualPos.getY()) && (v.getPosition().getY() >= actualPos.getY() - areaOfControl)) 
                            ? getDistFromObstacle(actualPos.getY(), v.getPosition().getY()) : Optional.empty();
                case SOUTH_NORTH:
                    return ((v.getPosition().getY() >= actualPos.getY()) && (v.getPosition().getY() <= actualPos.getY() + areaOfControl)) 
                    ? getDistFromObstacle(v.getPosition().getY(), actualPos.getY()) : Optional.empty();
                default:
                    return Optional.empty();
                }
            }
        }
        return Optional.empty();
    }

    private Optional<Integer> getDistFromObstacle(final int pos1, final int pos2) {
        return Optional.of(pos1 - pos2 - 1);
    }

    public final Map<Status, Optional<Integer>> getTrafficLightObstacle(final Point actualPos, final int areaOfControl, final DirOfMovement sense, final Set<TrafficLight> trafficLights) {
        TrafficLight light = trafficLights.stream().filter(x -> x.getSense().equals(sense)).findFirst().get();
        switch (sense) {
        case EAST_WEST:
            return ((light.getPosition().getX() <= actualPos.getX()) && (light.getPosition().getX() >= actualPos.getX() - areaOfControl))
                    ?   new HashMap<>() {
                        private static final long serialVersionUID = 1L;
                        {
                            put(light.getStatus(), getDistFromObstacle(actualPos.getX(), light.getPosition().getX()));
                        }}
                        : new HashMap<>() {
                        private static final long serialVersionUID = 1L;
                        {
                            put(light.getStatus(), Optional.empty());
                        }};
        case WEST_EAST:
            return ((light.getPosition().getX() >= actualPos.getX()) && (light.getPosition().getX() <= actualPos.getX() + areaOfControl))
                    ? new HashMap<Status, Optional<Integer>>() {
                        private static final long serialVersionUID = 1L;
                        {
                            put(light.getStatus(), getDistFromObstacle(light.getPosition().getX(), actualPos.getX()));
                        }} 
                    : new HashMap<>() {
                    private static final long serialVersionUID = 1L;
                    {
                        put(light.getStatus(), Optional.empty());
                    }};
        case NORTH_SOUTH:
            return ((light.getPosition().getY() <= actualPos.getY()) && (light.getPosition().getY() >= actualPos.getY() - areaOfControl)) 
                    ? new HashMap<>() {
                    private static final long serialVersionUID = 1L;
                    {
                        put(light.getStatus(), getDistFromObstacle(actualPos.getY(), light.getPosition().getY())); 
                    }}
                    : new HashMap<>() {
                    private static final long serialVersionUID = 1L;
                    {
                        put(light.getStatus(), Optional.empty());
                    }};
        case SOUTH_NORTH:
            return ((light.getPosition().getY() >= actualPos.getY()) && (light.getPosition().getY() <= actualPos.getY() + areaOfControl)) 
            ? new HashMap<>() {
            private static final long serialVersionUID = 1L;
            {
                put(light.getStatus(), getDistFromObstacle(light.getPosition().getY(), actualPos.getY()));
            }}
            : new HashMap<>() {
            private static final long serialVersionUID = 1L;
            {
                put(light.getStatus(), Optional.empty());
            }};
        default:
            return null;
        }
    }

}
