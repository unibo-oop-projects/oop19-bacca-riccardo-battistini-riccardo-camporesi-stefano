package model.entities;

import org.apache.commons.lang3.tuple.Pair;

public class VehicleImpl implements Vehicle {

private static final int MAXVEL; /*???*/
private static final int MAXACC; /*?????*/

private int velocity;
private int acceleration;
private int areaOfControl;
private Pair<Integer, Integer> position;
private final Pair<Integer, Integer> departure;
private final Pair<Integer, Integer> destination;

/**
 * Constructor to create a {@link Vehicle}.
 * @param velocity -the vehicle velocity.
 * @param acceleration -the vehicle acceleration.
 * @param areaOfControl - the sight of the driver
 */
//visibilità al solo package

VehicleImpl(final int vel, final int acc, final int areaOfC, final Pair<Integer, Integer> start, final Pair<Integer, Integer> end) {
 this.velocity = vel;
 this.acceleration = acc;
 this.areaOfControl = areaOfC;
 this.departure = start;
 this.position = start;
 this.destination = end;
}

/**
 *  {@inheritDoc}
 */
@Override
public int getVelocity() {

 return this.velocity;
}

/**
 *  {@inheritDoc}
 */
@Override
public int getAcceleration() {

 return this.acceleration;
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
public void incVelocity() {

 this.velocity++;
 this.controllVel();
}

/**
 *  {@inheritDoc}
 */
@Override
public void dimVelocity() {

 this.velocity--;
 this.controllVel();
}

/**
 *  {@inheritDoc}
 */
@Override
public void incAcceleration() {

 this.acceleration++;
 this.controllAcc();
}
/**
 *  {@inheritDoc}
 */
@Override
public void dimAcceleration() {

 this.acceleration--;
 this.controllAcc();
}

/**
 * a private method that checks that velocity is within limits.
 */
private void controllVel() {

 this.velocity = this.velocity < 0 ? 0 : this.velocity; 
 this.velocity = this.velocity > MAXVEL ? 10 : this.velocity;
}
/**
 * a private method that checks that acceleration is within limits.
 */
private void controllAcc() {

 this.acceleration = this.acceleration < 0 ? 0 : this.acceleration;
 this.acceleration = this.acceleration > MAXACC ? 10 : this.acceleration;
}

}
