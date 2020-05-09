package model.entities.vehicle;

import constraints.DirOfMovement;
import model.environment.Point;

/**
 *
 */
public interface Vehicle {

    /**
     * 
     */
    enum Status {
        RUNNING, IDLE, ENTERING, EXITING
    }

    /**
     * @return the vehicle velocity.
     */
    int getVelocity();

    /**
     * 
     * @return the sight of the driver
     */
    int getAreaOfControl();

    /**
     * 
     * @param pos
     */
    void setPosition(Point pos);

    Point getPosition();

    /**
     * 
     * @return the start position of the vehicle
     */
    Point getDeparture();

    /**
     * 
     * @return the ending position of the vehicle
     */
    Point getDestination();

    /**
     * increase the vehicle velocity.
     * 
     * @param velocity
     */
    void setVelocity(int velocity);

    /**
     * 
     * @return sense
     */
    DirOfMovement getSense();

    /**
     * 
     * @return
     */
    Status getStatus();

    /**
     * 
     * @param status
     */
    void setStatus(final Status status);

    @Override
    String toString();

}
