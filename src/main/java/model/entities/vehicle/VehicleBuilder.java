package model.entities.vehicle;

import org.apache.commons.lang3.tuple.Pair;

import model.ModelConstraints.DirOfMovement;

public class VehicleBuilder {

private int velocity;
private Pair<Integer, Integer> departure;
private Pair<Integer, Integer> destination;
private int areaOfControl;
private DirOfMovement sense;

public final VehicleBuilder setSense(DirOfMovement sense) {
    this.sense = sense;
    return this;
}

/**
 * 
 * @param x coordinate x of the vehicle
 * @param y coordinate y of the vehicle
 * @return the starting position of the vehicle
 */
public VehicleBuilder setDeparture(final int x, final int y) {
  this.departure = Pair.of(x, y);
  return this;
}

/**
 * 
 * @param x coordinate x of the vehicle
 * @param y coordinate y of the vehicle
 * @return the ending position of the vehicle
 */
public VehicleBuilder setDestination(final int x, final int y) {
  this.destination = Pair.of(x, y);
  return this;
}

/**
 * 
 * @param vel the vehicle velocity 
 * @return this velocity
 */
public VehicleBuilder setVelocity(final int vel) {
 this.velocity = vel;
 return this;
}

/**
 * 
 * @param areaOfC represents sight of the driver
 * @return this areaOfControl
 */
public VehicleBuilder setAreaOfControl(final int areaOfC) {
  this.areaOfControl = areaOfC;
  return this;
}

/**
 * 
 * @return a Vehicle
 */
public Vehicle build() {
    return new VehicleImpl(velocity, areaOfControl, departure, destination, sense);
}

}
