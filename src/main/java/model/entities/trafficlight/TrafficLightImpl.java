package model.entities.trafficlight;

import org.apache.commons.lang3.tuple.Pair;

public class TrafficLightImpl implements TrafficLight {

    private Status status;
    private Pair<Integer, Integer> position;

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

    public final Pair<Integer, Integer> getPosition() {
        return this.position;
    }


    public final void setPosition(final Pair<Integer, Integer> position) {
        this.position = position;
    }


}
