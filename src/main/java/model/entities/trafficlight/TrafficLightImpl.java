package model.entities.trafficlight;

import model.environment.Point;

public class TrafficLightImpl implements TrafficLight {

    private Status status;
    private Point position;

    public TrafficLightImpl() {
        this.status = Status.GREEN;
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

}
