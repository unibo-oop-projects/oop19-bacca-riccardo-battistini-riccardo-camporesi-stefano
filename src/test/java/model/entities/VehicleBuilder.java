package model.entities;

import org.apache.commons.lang3.tuple.Pair;

public class VehicleBuilder {

private int MAXVEL = 20;
private int MAXACC = 10;


private int velocity;
private int acceleration;
private Pair<Integer, Integer> departure;
private Pair<Integer, Integer> destination;
private int areaOfControl;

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
 * @param acc the vehicle acceleration
 * @return this acceleration
 */
public VehicleBuilder setAcceleration(final int acc) {
 this.acceleration = acc;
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
    return new VehicleImpl(velocity, acceleration, areaOfControl, departure, destination);
}

}
