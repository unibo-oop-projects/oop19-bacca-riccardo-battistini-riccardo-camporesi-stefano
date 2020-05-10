package model.entities.vehicle;

import constraints.DirOfMovement;
import model.environment.Point;
import static constraints.VehicleConstraints.Status;

/**
 * 
 */
public class VehicleImpl implements Vehicle {

    private int velocity;
    private int areaOfControl;
    private Point position;
    private final Point departure;
    private final Point destination;
    private DirOfMovement sense;
    private Status status;

    /**
     * Constructor to create a {@link Vehicle}.
     * @param velocity -the vehicle velocity.
     * @param acceleration -the vehicle acceleration.
     * @param areaOfControl - the sight of the driver
     */
    // package-private visibility
    VehicleImpl(final int vel, final int areaOfC, final Point start, final Point end, final DirOfMovement sense, final Status status) {
    this.velocity = vel;
    this.areaOfControl = areaOfC;
    this.departure = start;
    this.position = start;
    this.destination = end;
    this.sense = sense;
    this.status = status;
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
     * {@inheritDoc}
     */
    @Override
    public Point getPosition() {
        return this.position;
    }

    /**
     * {@inheritDoc}
     */
    public void setPosition(final Point pos) {
        this.position = pos;
    }

    /**
     * 
     * {@inheritDoc}
     */
    @Override
    public Point getDeparture() {
        return this.departure;
    }

    /**
     * 
     * {@inheritDoc}
     */
    @Override
    public Point getDestination() {
        return this.destination;
    }

    /**
     *  {@inheritDoc}
     */
    @Override
    public void setVelocity(final int velocity) {
        this.velocity = velocity;
    }

    /**
     * {@inheritDoc}
     */
    public DirOfMovement getSense() {
        return sense;
    }
 
    /**
     * {@inheritDoc}
     */
    public Status getStatus() {
        return status;
    }

    /**
     * {@inheritDoc}
     */
    public void setStatus(final Status status) {
        this.status = status;
    }

    /**
     * 
     */
    public String toString() {
        return "vel = " + getVelocity() + "     pos = " + getPosition() + "    senso = " + getSense();

    }


}
