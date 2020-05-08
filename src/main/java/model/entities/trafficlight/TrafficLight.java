package model.entities.trafficlight;


import constraints.DirOfMovement;
import model.Entity;
import model.environment.Point;

public interface TrafficLight extends Entity {

    /**
     * 
     */
    enum Status {
        GREEN, RED, YELLOW
    }

   /**
    * @return the status of the traffic light
    */
    Status getStatus();

    /**
     * switch the status of the traffic light following the sequence GREEN-YELLOW-RED.
     */
    void updateStatus();

    /**
     * 
     * @param position where the stop line is located.
     */
    void setPosition(Point position);


     DirOfMovement getSense();

     void setSense(DirOfMovement sense);

 
}
