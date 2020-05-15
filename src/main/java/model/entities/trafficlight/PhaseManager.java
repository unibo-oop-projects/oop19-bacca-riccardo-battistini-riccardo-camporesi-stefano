package model.entities.trafficlight;

public interface PhaseManager<T> extends TrafficLightSubject {

    /**
     * Tells the phaseManager that a slice of time is passed. Eventually the phase
     * manager will update the phase of each TrafficLight that is currently
     * observing.
     */
    void update();

    /**
     * @return The current phase
     */
    T getCurrentPhase();

    /**
     * @return The time remaining until the next phase change
     */
    int getCurrentPhaseDuration();

}
