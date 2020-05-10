package model.entities.trafficlight;

import constraints.DirOfMovement;
import model.environment.Point;

public interface TrafficLight extends TrafficLightObserver {

    /**
     * 
     */
    enum Phase {
        GREEN, RED, YELLOW
    }

    /**
     * @return the status of the traffic light
     */
    Phase getCurrentPhase();

    /**
     * 
     * @param position where the stop line is located.
     */
    void setPosition(Point position);

    Point getPosition();

    DirOfMovement getSense();

    void setSense(DirOfMovement sense);

}
