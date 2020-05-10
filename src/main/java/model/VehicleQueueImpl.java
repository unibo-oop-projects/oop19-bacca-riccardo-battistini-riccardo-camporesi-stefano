package model;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

import model.entities.road.Road;
import model.entities.vehicle.Vehicle;
import model.environment.Point;

import static constraints.VehicleConstraints.Status;

public final class VehicleQueueImpl implements VehicleQueue {


    public void attachToLane(final Set<Vehicle> vehicles, final Set<Road> roads) {
        vehicles.forEach(v -> {
            if (v.getStatus().equals(Status.ENTERING)) {
                v.setPosition(findStart(v, roads));
            }
        });
    }

    @Override
    public void flush(final Vehicle v) {
        if (v.getStatus().equals(Status.EXITING)) {
            v.setStatus(Status.ENTERING);
        }
    }


    private Point findStart(final Vehicle vehicle, final Set<Road> roads) {
        Queue<Point> startPoint = new LinkedList<>();
        roads.stream().flatMap(i -> i.getRoads().entrySet().stream())
                      .flatMap(j -> j.getValue().stream())
                      .filter(k -> k.getSense().equals(vehicle.getSense()))
                      .forEach(l -> startPoint.add(l.getStart()));
       return startPoint.poll();
    }


}
