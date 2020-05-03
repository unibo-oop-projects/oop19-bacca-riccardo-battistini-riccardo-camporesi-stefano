package model.entities.trafficlight;

/**
 * Questa classe usa {@link Point}.
 */
public class TrafficLightImpl implements TrafficLight {

    private Status status;

    /**
     * 
     */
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

            case GREEN:  this.status = Status.YELLOW;
                    break;
            case YELLOW:  this.status = Status.RED;
                    break;
            case RED:  this.status = Status.GREEN;
                    break;
            default:
            break;
        }
    }
}
