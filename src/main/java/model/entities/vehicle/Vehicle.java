package model.entities.vehicle;

<<<<<<< HEAD
import model.ModelConstraints.DirOfMovement;
import model.entities.vehicle.Vehicle.Status;
=======
import constraints.DirOfMovement;
>>>>>>> c46d0c02bdb46dd3a8509324ca2048523e2a58d4
import model.environment.Point;

/**
 * 
 */
public interface Vehicle {

/**
 * 
 */
enum Status {

  RUNNING, IDLE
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
 * @return the position of the vehicle
 */
Point getPosition();

/**
 * 
 * @param pos
 */
void setPosition(Point pos);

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


String toString();

}
