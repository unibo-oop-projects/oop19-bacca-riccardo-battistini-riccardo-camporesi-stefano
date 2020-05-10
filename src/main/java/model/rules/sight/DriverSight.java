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
import model.entities.trafficlight.TrafficLight.Phase;

public class DriverSight {

    public final Optional<Integer> getObstacle(final Vehicle vehicle, final Set<Vehicle> set, final Point crossRoad,
            final TurningLeft turn) {
        final Set<Vehicle> equalSense = set.stream()
                .filter(x -> x.getSense().equals(vehicle.getSense()) && !x.getPosition().equals(vehicle.getPosition()))
                .collect(Collectors.toSet());
        if (turn.canTurnLeft(vehicle, set, crossRoad)) {
            if (equalSense.isEmpty()) {
                return Optional.empty();
            } else {
                for (final Vehicle v : equalSense) {
                    switch (vehicle.getSense()) {
                    case EAST_WEST:
                        return ((v.getPosition().getX() <= vehicle.getPosition().getX()) && (v.getPosition()
                                .getX() >= vehicle.getPosition().getX() - vehicle.getAreaOfControl()))
                                        ? this.getDistFromObstacle(vehicle.getPosition().getX(), v.getPosition().getX())
                                        : Optional.empty();
                    case WEST_EAST:
                        return ((v.getPosition().getX() >= vehicle.getPosition().getX()) && (v.getPosition()
                                .getX() <= vehicle.getPosition().getX() + vehicle.getAreaOfControl()))
                                        ? this.getDistFromObstacle(v.getPosition().getX(), vehicle.getPosition().getX())
                                        : Optional.empty();
                    case NORTH_SOUTH:
                        return ((v.getPosition().getY() <= vehicle.getPosition().getY()) && (v.getPosition()
                                .getY() >= vehicle.getPosition().getY() - vehicle.getAreaOfControl()))
                                        ? this.getDistFromObstacle(vehicle.getPosition().getY(), v.getPosition().getY())
                                        : Optional.empty();
                    case SOUTH_NORTH:
                        return ((v.getPosition().getY() >= vehicle.getPosition().getY()) && (v.getPosition()
                                .getY() <= vehicle.getPosition().getY() + vehicle.getAreaOfControl()))
                                        ? this.getDistFromObstacle(v.getPosition().getY(), vehicle.getPosition().getY())
                                        : Optional.empty();
                    default:
                        return Optional.empty();
                    }
                }
            }
            return Optional.empty();
        } else {
            return Optional.of(0);
        }
    }

    private Optional<Integer> getDistFromObstacle(final int pos1, final int pos2) {
        return Optional.of(pos1 - pos2 - 1);
    }

    public final Map<Phase, Optional<Integer>> getTrafficLightObstacle(final Point actualPos, final int areaOfControl,
            final DirOfMovement sense, final Set<TrafficLight> trafficLights) {
        final TrafficLight light = trafficLights.stream().filter(x -> x.getSense().equals(sense)).findFirst().get();
        switch (sense) {
        case EAST_WEST:
            return ((light.getPosition().getX() <= actualPos.getX())
                    && (light.getPosition().getX() >= actualPos.getX() - areaOfControl))
                            ? new HashMap<Phase, Optional<Integer>>() {
                                private static final long serialVersionUID = 1L;
                                {
                                    this.put(light.getCurrentPhase(), DriverSight.this
                                            .getDistFromObstacle(actualPos.getX(), light.getPosition().getX()));
                                }
                            }
                            : new HashMap<Phase, Optional<Integer>>() {
                                private static final long serialVersionUID = 1L;
                                {
                                    this.put(light.getCurrentPhase(), Optional.empty());
                                }
                            };
        case WEST_EAST:
            return ((light.getPosition().getX() >= actualPos.getX())
                    && (light.getPosition().getX() <= actualPos.getX() + areaOfControl))
                            ? new HashMap<Phase, Optional<Integer>>() {
                                private static final long serialVersionUID = 1L;
                                {
                                    this.put(light.getCurrentPhase(), DriverSight.this
                                            .getDistFromObstacle(light.getPosition().getX(), actualPos.getX()));
                                }
                            }
                            : new HashMap<Phase, Optional<Integer>>() {
                                private static final long serialVersionUID = 1L;
                                {
                                    this.put(light.getCurrentPhase(), Optional.empty());
                                }
                            };
        case NORTH_SOUTH:
            return ((light.getPosition().getY() <= actualPos.getY())
                    && (light.getPosition().getY() >= actualPos.getY() - areaOfControl))
                            ? new HashMap<Phase, Optional<Integer>>() {
                                private static final long serialVersionUID = 1L;
                                {
                                    this.put(light.getCurrentPhase(), DriverSight.this
                                            .getDistFromObstacle(actualPos.getY(), light.getPosition().getY()));
                                }
                            }
                            : new HashMap<Phase, Optional<Integer>>() {
                                private static final long serialVersionUID = 1L;
                                {
                                    this.put(light.getCurrentPhase(), Optional.empty());
                                }
                            };
        case SOUTH_NORTH:
            return ((light.getPosition().getY() >= actualPos.getY())
                    && (light.getPosition().getY() <= actualPos.getY() + areaOfControl))
                            ? new HashMap<Phase, Optional<Integer>>() {
                                private static final long serialVersionUID = 1L;
                                {
                                    this.put(light.getCurrentPhase(), DriverSight.this
                                            .getDistFromObstacle(light.getPosition().getY(), actualPos.getY()));
                                }
                            }
                            : new HashMap<Phase, Optional<Integer>>() {
                                private static final long serialVersionUID = 1L;
                                {
                                    this.put(light.getCurrentPhase(), Optional.empty());
                                }
                            };
        default:
            return null;
        }
    }

}
