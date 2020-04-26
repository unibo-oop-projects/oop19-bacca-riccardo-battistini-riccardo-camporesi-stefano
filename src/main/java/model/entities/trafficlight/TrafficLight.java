package model.entities.trafficlight;

public interface TrafficLight {

 enum Status {

   GREEN, RED, YELLOW
 }
/**
 * 
 * @return the status of the traffic light
 */
 Status getStatus();
 
 /**
  * switch the status of the traffic light following the sequence GREEN-YELLOW-RED.
  */
 void setStatus();
}
