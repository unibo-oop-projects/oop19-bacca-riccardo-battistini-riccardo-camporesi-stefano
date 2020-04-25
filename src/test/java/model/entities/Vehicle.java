package model.entities;

import org.apache.commons.lang3.tuple.Pair;

public interface Vehicle {

/**
 * @return the vehicle velocity. 
 */
int getVelocity();

/**
 * @return the vehicle acceleration.
 */
int getAcceleration();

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
void incVelocity();

/**
 * decreases the vehicle velocity.
 */
void dimVelocity();

/**
 * increase the vehicle acceleration.
 */
void incAcceleration();

/**
 * decrease the vehicle acceleration.
 */
void dimAcceleration();


}
