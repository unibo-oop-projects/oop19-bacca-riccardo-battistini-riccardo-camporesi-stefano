package model.entities.vehicle;

import org.apache.commons.lang3.tuple.Pair;

import model.ModelConstraints.DirOfMovement;

public class VehicleImpl implements Vehicle {

private int velocity;
private int areaOfControl;
private Pair<Integer, Integer> position;
private final Pair<Integer, Integer> departure;
private final Pair<Integer, Integer> destination;
private DirOfMovement sense;

/**
 * Constructor to create a {@link Vehicle}.
 * @param velocity -the vehicle velocity.
 * @param acceleration -the vehicle acceleration.
 * @param areaOfControl - the sight of the driver
 */
//visibilità al solo package

VehicleImpl(final int vel, final int areaOfC, final Pair<Integer, Integer> start, final Pair<Integer, Integer> end, final DirOfMovement sense) {
 this.velocity = vel;
 this.areaOfControl = areaOfC;
 this.departure = start;
 this.position = start;
 this.destination = end;
 this.sense = sense;
}

/**
 *  {@inheritDoc}
 */
@Override
public int getVelocity() {

 return this.velocity;
}


/**
 * {@inheritDoc}
 */
@Override
public int getAreaOfControl() {

return this.areaOfControl;
}

/**
 * 
 * {@inheritDoc}
 */
@Override
public Pair<Integer, Integer> getPosition() {

 return this.position;
}

public void setPosition(Pair<Integer, Integer> pos) {
 this.position = pos;
 
}

/**
 * 
 * {@inheritDoc}
 */
@Override
public Pair<Integer, Integer> getDeparture() {

 return this.departure;
}

/**
 * 
 * {@inheritDoc}
 */
@Override
public Pair<Integer, Integer> getDestination() {

 return this.destination;
}

/**
 *  {@inheritDoc}
 */
@Override
public void setVelocity(int velocity) {

 this.velocity = velocity;
}

public DirOfMovement getSense() {
    return sense;
}


}
