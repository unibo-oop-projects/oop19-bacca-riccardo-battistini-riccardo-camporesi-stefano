package model;

public class ScenarioParameters {

    private int carFromNorth;

    private int carFromSouth;
    private int carFromEast;
    private int carFromWest;

    private int maxVel;

    private int greenLightTime;
    private int redLightTime;

    private int enableDynamicTrafficLight;

    public final int getCarFromNorth() {
        return carFromNorth;
    }

    public final void setCarFromNorth(final int carFromNorth) {
        this.carFromNorth = carFromNorth;
    }

    public final int getCarFromSouth() {
        return carFromSouth;
    }

    public final void setCarFromSouth(final int carFromSouth) {
        this.carFromSouth = carFromSouth;
    }

    /**
     * @return the carFromEast
     */
    public int getCarFromEast() {
        return carFromEast;
    }

    /**
     * @param carFromEast the carFromEast to set
     */
    public void setCarFromEast(final int carFromEast) {
        this.carFromEast = carFromEast;
    }

    /**
     * @return the carFromWest
     */
    public int getCarFromWest() {
        return carFromWest;
    }

    /**
     * @param carFromWest the carFromWest to set
     */
    public void setCarFromWest(final int carFromWest) {
        this.carFromWest = carFromWest;
    }

    /**
     * @return the maxAcc
     */
    public int getMaxVel() {
        return maxVel;
    }

    /**
     * @param maxVel the maxDec to set
     */
    public void setMaxVel(final int maxVel) {
        this.maxVel = maxVel;
    }

    /**
     * @return the greenLightTime
     */
    public int getGreenLightTime() {
        return greenLightTime;
    }

    /**
     * @param greenLightTime the greenLightTime to set
     */
    public void setGreenLightTime(final int greenLightTime) {
        this.greenLightTime = greenLightTime;
    }

    /**
     * @return the redLightTime
     */
    public int getRedLightTime() {
        return redLightTime;
    }

    /**
     * @param redLightTime the redLightTime to set
     */
    public void setRedLightTime(final int redLightTime) {
        this.redLightTime = redLightTime;
    }

    /**
     * @return the enableDynamicTrafficLight
     */
    public int getEnableDynamicTrafficLight() {
        return enableDynamicTrafficLight;
    }

    /**
     * @param enableDynamicTrafficLight the enableDynamicTrafficLight to set
     */
    public void setEnableDynamicTrafficLight(final int enableDynamicTrafficLight) {
        this.enableDynamicTrafficLight = enableDynamicTrafficLight;
    }



}
