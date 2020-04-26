package model.entities.vehicle;

import org.apache.commons.lang3.tuple.Pair;

import model.ModelConstraints.DirOfMovement;

public interface Vehicle {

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
Pair<Integer, Integer> getPosition();

void setPosition(Pair<Integer, Integer> pos);

/**
 * 
 * @return the start position of the vehicle
 */
Pair<Integer, Integer> getDeparture();

/**
 * 
 * @return the ending position of the vehicle
 */
Pair<Integer, Integer> getDestination();

/**
 * increase the vehicle velocity.
 */
void setVelocity(int velocity);


DirOfMovement getSense();

}
