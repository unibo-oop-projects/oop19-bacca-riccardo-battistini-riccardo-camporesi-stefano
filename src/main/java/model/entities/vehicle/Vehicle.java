package model.entities.vehicle;

<<<<<<< HEAD
import model.entities.vehicle.Vehicle.Status;
import constraints.DirOfMovement;
=======
import constraints.DirOfMovement;
import model.Entity;
>>>>>>> 405d80dfecd5def32245c02780742d731218647b
import model.environment.Point;

/**
 * 
 */
public interface Vehicle extends Entity {

/**
 * 
 */
enum Status {

  RUNNING, IDLE, ENTERING, EXTERTING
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
