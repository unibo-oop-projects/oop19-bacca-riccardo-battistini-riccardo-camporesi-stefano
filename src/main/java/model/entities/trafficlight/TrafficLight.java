package model.entities.trafficlight;


import model.ModelConstraints.DirOfMovement;
import model.environment.Point;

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

     Point getPosition();

     void setPosition(Point position);

     DirOfMovement getSense();

     void setSense(DirOfMovement sense);
 
}
