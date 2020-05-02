package model.entities.trafficlight;

import org.apache.commons.lang3.tuple.Pair;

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

     Pair<Integer, Integer> getPosition();

     void setPosition(Pair<Integer, Integer> position);

 
}
