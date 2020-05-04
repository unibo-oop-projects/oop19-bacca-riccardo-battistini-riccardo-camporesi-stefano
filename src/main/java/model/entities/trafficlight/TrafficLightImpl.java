package model.entities.trafficlight;

import model.ModelConstraints.DirOfMovement;
import model.environment.Point;

public class TrafficLightImpl implements TrafficLight {

    private Status status;
    private Point position;
    private DirOfMovement sense;

    public TrafficLightImpl(final Point position, final DirOfMovement sense) {
        this.status = Status.GREEN;
        this.position = position;
        this.sense = sense;
    }

    /**
     *  {@inheritDoc}
     */
    @Override
    public Status getStatus() {
        return this.status;
    }

    /**
     *  {@inheritDoc}
     */
    @Override
    public void setStatus() {

        switch (status) {

            case GREEN:
                this.status = Status.YELLOW;
                break;
            case YELLOW:
                this.status = Status.RED;
                break;
            case RED:
                this.status = Status.GREEN;
                break;
            default:
                break;
        }

    }

    public final Point getPosition() {
        return this.position;
    }


    public final void setPosition(final Point position) {
        this.position = position;
    }

    /**
     * @return the sense
     */
    public DirOfMovement getSense() {
        return sense;
    }

    /**
     * @param sense the sense to set
     */
    public void setSense(final DirOfMovement sense) {
        this.sense = sense;
    }

}
